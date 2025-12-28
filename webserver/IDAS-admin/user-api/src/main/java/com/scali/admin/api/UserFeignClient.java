package com.scali.admin.api;

import com.scali.admin.dto.UserAuthInfo;
import com.scali.common.web.config.FeignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.scali.common.base.result.*;
import org.springframework.web.bind.annotation.RequestMapping;


@FeignClient(value = "IDAS-admin", fallback = UserFeignFallbackClient.class)
public interface UserFeignClient {

    @GetMapping("/api/v1/users/{username}/authinfo")
    Result<UserAuthInfo> getUserAuthInfo(@PathVariable String username);

    @GetMapping("/api/v1/users/iscreate/{username}/{password}")
    Result<Boolean> booleanUser(@PathVariable("username") String username,@PathVariable("password") String password);
}
