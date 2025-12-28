package com.scali.gateway.captcha;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.io.FastByteArrayOutputStream;
import cn.hutool.core.util.IdUtil;
import com.google.code.kaptcha.impl.DefaultKaptcha;
import com.scali.common.base.constant.SecurityConstants;
import com.scali.common.base.result.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.server.HandlerFunction;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * @Author:HE
 * @Date:Created in 18:07 2023/4/6
 * @Description:生成随机码；缓存到redis，将图片和uuid返回给前端;
 * 利用webflux性能优势。
 */
@Component
@RequiredArgsConstructor
public class CaptchaHandler implements HandlerFunction<ServerResponse> {
    private final StringRedisTemplate redisTemplate;
    /**
     * 验证码值的有效期(单位:秒)，默认:120
     */
    @Value("${captcha.ttl:120}")
    long captchaValueTtl ;
    @Override
    public Mono<ServerResponse> handle(ServerRequest request) {
        DefaultKaptcha captchaProducer = CaptchaProvider.getDefaultKaptcha();
//        随机生成字符串，放到redis中
        String createText = captchaProducer.createText();
        String uuid = IdUtil.simpleUUID();
        redisTemplate.opsForValue().set(SecurityConstants.VERIFY_CODE_KEY_PREFIX+uuid,createText, captchaValueTtl, TimeUnit.SECONDS);

        BufferedImage challenge = captchaProducer.createImage(createText);

        FastByteArrayOutputStream fastByteArrayOutputStream = new FastByteArrayOutputStream();
        try {
            ImageIO.write(challenge, "png", fastByteArrayOutputStream);
        } catch (IOException e) {
            return Mono.error(e);
        }

        java.util.Map resultMap = new HashMap<String, String>();
        resultMap.put("uuid", uuid);
        resultMap.put("img", Base64.encode(fastByteArrayOutputStream.toByteArray()));

        return ServerResponse.status(HttpStatus.OK).body(BodyInserters.fromValue(Result.success(resultMap)));
    }

}
