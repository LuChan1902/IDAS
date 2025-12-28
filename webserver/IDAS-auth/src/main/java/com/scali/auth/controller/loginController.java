package com.scali.auth.controller;

import com.scali.common.base.result.Result;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.common.exceptions.InvalidGrantException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;

/**
 * @Author:HE
 * @Date:Created in 12:54 2023/4/15
 * @Description:
 */
@Controller
public class loginController {
    @RequestMapping("/login")
    public String toLogin(){
        return "login";
    }

    @GetMapping("/test")
    public Result test() {
        throw new InvalidGrantException("Test Exception");
    }
}
