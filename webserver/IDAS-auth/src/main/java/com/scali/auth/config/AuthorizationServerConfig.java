package com.scali.auth.config;

import cn.hutool.http.HttpStatus;
import cn.hutool.json.JSONUtil;
import com.scali.admin.api.UserFeignClient;
import com.scali.auth.Granter.Captcha.CaptchaGranter;
import com.scali.auth.exception.AuthExceptionHandler;
import com.scali.auth.extension.PreAuthenticatedUserDetailsService;
import com.scali.auth.userdetails.user.SysUserDetailsServiceImpl;
import com.scali.common.base.constant.SecurityConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.oauth2.config.annotation.configurers.ClientDetailsServiceConfigurer;
import org.springframework.security.oauth2.config.annotation.web.configuration.AuthorizationServerConfigurerAdapter;
import org.springframework.security.oauth2.config.annotation.web.configuration.EnableAuthorizationServer;
import org.springframework.security.oauth2.config.annotation.web.configurers.AuthorizationServerEndpointsConfigurer;
import org.springframework.security.oauth2.config.annotation.web.configurers.AuthorizationServerSecurityConfigurer;
import org.springframework.security.oauth2.provider.CompositeTokenGranter;
import org.springframework.security.oauth2.provider.TokenGranter;
import org.springframework.security.oauth2.provider.client.JdbcClientDetailsService;
import org.springframework.security.oauth2.provider.token.DefaultTokenServices;
import org.springframework.security.oauth2.provider.token.TokenEnhancer;
import org.springframework.security.oauth2.provider.token.TokenEnhancerChain;
import org.springframework.security.oauth2.provider.token.store.JwtAccessTokenConverter;
import org.springframework.security.oauth2.provider.token.store.JwtTokenStore;
import org.springframework.security.rsa.crypto.KeyStoreKeyFactory;
import org.springframework.security.web.AuthenticationEntryPoint;
import com.scali.common.base.result.*;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationProvider;

import javax.sql.DataSource;
import java.security.KeyPair;
import java.util.*;

@Configuration
@EnableAuthorizationServer
public class AuthorizationServerConfig extends AuthorizationServerConfigurerAdapter {
	@Autowired
	private AuthenticationManager authenticationManager;
	@Autowired
	private StringRedisTemplate redisTemplate;
	@Autowired
	private SysUserDetailsServiceImpl sysUserDetailsService;

	@Autowired
	private AuthExceptionHandler authExceptionHandler;

	@Autowired
	private TokenEnhancer tokenEnhancer;
	@Autowired
	private DataSource dataSource;
	@Autowired
	private UserFeignClient userFeignClient;
	@Override
	public void configure(AuthorizationServerSecurityConfigurer security) throws Exception {
		security.allowFormAuthenticationForClients()
				.tokenKeyAccess("isAuthenticated()");
	}



	/**
	 * OAuth2客户端
	 */
	@Override
	public void configure(ClientDetailsServiceConfigurer clients) throws Exception {
		clients.withClientDetails(jdbcClientDetailsService());
	}
	/**
	 * 配置授权（authorization）以及令牌（token）的访问端点和令牌服务(token services)
	 */
	@Override
	public void configure(AuthorizationServerEndpointsConfigurer endpoints) {
		// Token增强
		TokenEnhancerChain tokenEnhancerChain = new TokenEnhancerChain();
		List<TokenEnhancer> tokenEnhancers = new ArrayList<>();
		tokenEnhancers.add(tokenEnhancer);
		tokenEnhancers.add(jwtAccessTokenConverter());
		tokenEnhancerChain.setTokenEnhancers(tokenEnhancers);

		// 获取原有默认授权模式(授权码模式、密码模式、客户端模式、简化模式)的授权者
		List<TokenGranter> granterList = new ArrayList<>(Arrays.asList(endpoints.getTokenGranter()));
//		补充captcha
		granterList.add(new CaptchaGranter(endpoints.getTokenServices(),endpoints.getClientDetailsService(),
				endpoints.getOAuth2RequestFactory(),authenticationManager,redisTemplate, userFeignClient));
		CompositeTokenGranter compositeTokenGranter = new CompositeTokenGranter(granterList);
		endpoints
				.tokenStore(jwtTokenStore())
				.authenticationManager(authenticationManager)
				.accessTokenConverter(jwtAccessTokenConverter())
				.tokenEnhancer(tokenEnhancerChain)
				.tokenGranter(compositeTokenGranter)
				.reuseRefreshTokens(true)
				.tokenServices(tokenServices(endpoints))
//				.exceptionTranslator(new CustomWebResponseExceptionTranslator())
//				存储code
//				.authorizationCodeServices(new JdbcAuthorizationCodeServices(dataSource))
		;
	}

	public DefaultTokenServices tokenServices(AuthorizationServerEndpointsConfigurer endpoints) {
		TokenEnhancerChain tokenEnhancerChain = new TokenEnhancerChain();
		List<TokenEnhancer> tokenEnhancers = new ArrayList<>();
		tokenEnhancers.add(tokenEnhancer);
		tokenEnhancers.add(jwtAccessTokenConverter());
		tokenEnhancerChain.setTokenEnhancers(tokenEnhancers);

		DefaultTokenServices tokenServices = new DefaultTokenServices();
		tokenServices.setTokenStore(endpoints.getTokenStore());
		tokenServices.setSupportRefreshToken(true);
		tokenServices.setClientDetailsService(jdbcClientDetailsService());
		tokenServices.setTokenEnhancer(tokenEnhancerChain);

		// 多用户体系下，刷新token再次认证客户端ID和 UserDetailService 的映射Map
		Map<String, UserDetailsService> clientUserDetailsServiceMap = new HashMap<>();
		clientUserDetailsServiceMap.put(SecurityConstants.ADMIN_CLIENT_ID, sysUserDetailsService); // 系统管理客户端

		// 刷新token模式下，重写预认证提供者替换其AuthenticationManager，可自定义根据客户端ID和认证方式区分用户体系获取认证用户信息
		PreAuthenticatedAuthenticationProvider provider = new PreAuthenticatedAuthenticationProvider();
		provider.setPreAuthenticatedUserDetailsService(new PreAuthenticatedUserDetailsService<>(clientUserDetailsServiceMap));
		tokenServices.setAuthenticationManager(new ProviderManager(Arrays.asList(provider)));

		/**
		 * refresh_token有两种使用方式：重复使用(true)、非重复使用(false)，默认为true
		 *  1 重复使用：access_token过期刷新时， refresh_token过期时间未改变，仍以初次生成的时间为准
		 *  2 非重复使用：access_token过期刷新时， refresh_token过期时间延续，在refresh_token有效期内刷新便永不失效达到无需再次登录的目的
		 */
		tokenServices.setReuseRefreshToken(true);
		return tokenServices;

	}
	@Bean
	public JwtTokenStore jwtTokenStore() {
		return new JwtTokenStore(jwtAccessTokenConverter());
	}


	/**
	 * 使用非对称加密算法对token签名
	 */
	@Bean
	@Primary
	public JwtAccessTokenConverter jwtAccessTokenConverter() {
		JwtAccessTokenConverter jwtAccessTokenConverter = new JwtAccessTokenConverter();
		jwtAccessTokenConverter.setKeyPair(keyPair());
		return jwtAccessTokenConverter;
	}

	/**
	 * 密钥库中获取密钥对(公钥+私钥)
	 * 有点麻烦。未使用，需要建立jwt.jks
	 */
	@Bean
	public KeyPair keyPair() {
		KeyStoreKeyFactory factory = new KeyStoreKeyFactory(new ClassPathResource("IDAS.jks"), "123456".toCharArray());
		KeyPair keyPair = factory.getKeyPair("IDAS", "123456".toCharArray());
		return keyPair;
	}
	@Bean
	public JdbcClientDetailsService jdbcClientDetailsService() {
		return new JdbcClientDetailsService(dataSource);
	}

	/**
	 * 自定义认证异常响应数据
	 */
	@Bean
	public AuthenticationEntryPoint authenticationEntryPoint() {
		return (request, response, e) -> {
			response.setStatus(HttpStatus.HTTP_OK);
			response.setHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);
			response.setHeader("Access-Control-Allow-Origin", "*");
			response.setHeader("Cache-Control", "no-cache");
			Result result = Result.failed(ResultCode.CLIENT_AUTHENTICATION_FAILED);
			response.getWriter().print(JSONUtil.toJsonStr(result));
			response.getWriter().flush();
		};
	}
}