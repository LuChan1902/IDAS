package com.scali.gateway.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author:HE
 * @Date:Created in 19:24 2023/11/16
 * @Description:处理udaclient客户端获取token的接口
 */
@RestController
@Slf4j
@RequestMapping("/uda")
@RequiredArgsConstructor
public class UDAController {
    @GetMapping("/code")
    public void udaToken(@RequestParam("code") String code){
        System.out.println("Auth code:"+code);
    }
}
