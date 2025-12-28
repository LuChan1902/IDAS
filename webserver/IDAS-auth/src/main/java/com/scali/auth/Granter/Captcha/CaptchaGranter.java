package com.scali.auth.Granter.Captcha;

import cn.hutool.core.util.StrUtil;
import com.scali.admin.api.UserFeignClient;
import com.scali.admin.dto.UserAuthInfo;
import com.scali.common.base.constant.SecurityConstants;
import com.scali.common.base.result.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.common.exceptions.InvalidGrantException;
import org.springframework.security.oauth2.provider.*;
import org.springframework.security.oauth2.provider.token.AbstractTokenGranter;
import org.springframework.security.oauth2.provider.token.AuthorizationServerTokenServices;
import org.springframework.util.Assert;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @Author:HE
 * @Date:Created in 17:38 2023/4/6
 * @Description:
 */
@Slf4j
public class CaptchaGranter extends AbstractTokenGranter {
    /**
     * 声明授权者 CaptchaTokenGranter 支持授权模式 captcha
     * 根据接口传值 grant_type = captcha 的值匹配到此授权者
     * 匹配逻辑详见下面的两个方法
     *  问题：springsecurity5及以上采用了新的资源包，过去的配置项不维护了，所以很多横线，但是运行正常；版本不可随便改动，容易跑不起来。
     *  如果可以后期会更新配置，但是估计够呛
     */
    private static final String GRANT_TYPE = "captcha";
    private final AuthenticationManager authenticationManager;
    private StringRedisTemplate redisTemplate;

    private final UserFeignClient userFeignClient;

    public CaptchaGranter(AuthorizationServerTokenServices tokenServices, ClientDetailsService clientDetailsService,
                               OAuth2RequestFactory requestFactory, AuthenticationManager authenticationManager,
                               StringRedisTemplate redisTemplate,
                          UserFeignClient userFeignClient) {
        super(tokenServices, clientDetailsService, requestFactory, GRANT_TYPE);
        this.authenticationManager = authenticationManager;
        this.redisTemplate = redisTemplate;
        this.userFeignClient = userFeignClient;
    }

    @Override
    protected OAuth2Authentication getOAuth2Authentication(ClientDetails client, TokenRequest tokenRequest) {

        Map<String, String> parameters = new LinkedHashMap(tokenRequest.getRequestParameters());

        // 验证码校验逻辑
        String validateCode = parameters.get("code");
        String uuid = parameters.get("uuid");

//        System.out.println(validateCode);
//        System.out.println(uuid);
        Assert.isTrue(StrUtil.isNotBlank(validateCode), "验证码不能为空");
        String validateCodeKey = SecurityConstants.VERIFY_CODE_KEY_PREFIX + uuid;

        // 从缓存取出正确的验证码和用户输入的验证码比对，格式"AUTH:VERIFY_CODE:***"
        String correctValidateCode = redisTemplate.opsForValue().get(validateCodeKey);
        Assert.isTrue(StrUtil.isNotBlank(correctValidateCode), "验证码已过期");
        Assert.isTrue(validateCode.equals(correctValidateCode), "您输入的验证码不正确");

        // 验证码验证通过，删除 Redis 的验证码
        redisTemplate.delete(validateCodeKey);

        String username = parameters.get("username");
        String password = parameters.get("password");
// 移除后续无用参数
        parameters.remove("password");
        parameters.remove("code");
        parameters.remove("uuid");

        // 和密码模式一样的逻辑
        Authentication userAuth = new UsernamePasswordAuthenticationToken(username, password);
        ((AbstractAuthenticationToken) userAuth).setDetails(parameters);

        try {
            userAuth = this.authenticationManager.authenticate(userAuth);
        } catch (AccountStatusException var8) {
            throw new InvalidGrantException(var8.getMessage());
        } catch (BadCredentialsException var9) {
            throw new InvalidGrantException(var9.getMessage());
        }


        if (userAuth != null && userAuth.isAuthenticated()) {
            OAuth2Request storedOAuth2Request = this.getRequestFactory().createOAuth2Request(client, tokenRequest);
            return new OAuth2Authentication(storedOAuth2Request, userAuth);
        } else {
            throw new InvalidGrantException("Could not authenticate user: " + username);
        }
    }
}
