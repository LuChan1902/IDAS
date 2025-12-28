package com.scali.auth.config;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.json.JSONUtil;
import com.scali.auth.Granter.Ldap.LdapAuthenticationProvider;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ldap.core.support.LdapContextSource;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

import org.springframework.security.config.ldap.LdapBindAuthenticationManagerFactory;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.ldap.userdetails.LdapAuthoritiesPopulator;
import org.springframework.web.cors.CorsUtils;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ConfigurationProperties(prefix = "security")
@Configuration
@EnableWebSecurity
@Slf4j
@RequiredArgsConstructor
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {
	private final UserDetailsService sysUserDetailsService;
	@Setter
	private List<String> ignoreUrls;

	@Override
	public void configure(WebSecurity web) throws Exception {
		web.ignoring().antMatchers("/js/**", "/css/**", "/images/**","/error");
	}
	@Override
	protected void configure(HttpSecurity http) throws Exception {
		if (CollectionUtil.isEmpty(ignoreUrls)) {
			ignoreUrls = Arrays.asList("/webjars/**", "/doc.html", "/swagger-resources/**", "/v2/api-docs");
		}
		http
				.authorizeRequests()
				.antMatchers(Convert.toStrArray(ignoreUrls)).permitAll()
				.antMatchers("/login").permitAll()
				.requestMatchers(CorsUtils::isPreFlightRequest).permitAll()
				.anyRequest().authenticated()
				.and()
				.formLogin().loginPage("/login")
				.and()
				.csrf().disable();
	}

	/**
	 * 认证管理对象
	 *
	 * @return
	 * @throws Exception
	 */
	@Bean
	public AuthenticationManager authenticationManagerBean() throws Exception {
		return super.authenticationManagerBean();
	}

//	@Bean
//	AuthenticationManager authenticationManager(LdapContextSource contextSource) {
//		LdapBindAuthenticationManagerFactory factory = new LdapBindAuthenticationManagerFactory(contextSource);
//		factory.setUserSearchFilter("(uid={0})");
//		return factory.createAuthenticationManager();
//	}

//	@Bean
//	LdapAuthoritiesPopulator authorities(LdapContextSource contextSource) {
//		String groupSearchBase = "ou=groups";
//		DefaultLdapAuthoritiesPopulator authorities = new DefaultLdapAuthoritiesPopulator
//				(contextSource, groupSearchBase);
//		authorities.setGroupSearchFilter("(member={0})");
//		return authorities;
//	}


	/**
	 * 添加自定义认证器
	 *
	 * @param auth
	 */
//	private final LdapAuthenticationProvider ldapAuthenticationProvider;
	@Override
	public void configure(AuthenticationManagerBuilder auth) throws Exception {
//		auth.authenticationProvider(daoAuthenticationProvider());
//		daoprovider和ldap肯定不可以同时存在，只能走ldap
		auth.authenticationProvider(ldapProvider());
	}

	@Bean
	public LdapAuthenticationProvider ldapProvider() {
		return new LdapAuthenticationProvider();
	}
	/**
	 * 设置默认的用户名密码认证授权提供者
	 *
	 * @return
	 */
	@Bean
	public DaoAuthenticationProvider daoAuthenticationProvider() {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
		provider.setUserDetailsService(sysUserDetailsService);
		provider.setPasswordEncoder(passwordEncoder());
		provider.setHideUserNotFoundExceptions(false); // 是否隐藏用户不存在异常，默认:true-隐藏；false-抛出异常；
		return provider;
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return PasswordEncoderFactories.createDelegatingPasswordEncoder();
	}
}