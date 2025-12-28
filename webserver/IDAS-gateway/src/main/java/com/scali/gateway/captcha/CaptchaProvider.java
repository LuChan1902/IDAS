package com.scali.gateway.captcha;

import com.google.code.kaptcha.impl.DefaultKaptcha;
import com.google.code.kaptcha.util.Config;

import java.util.Properties;

/**
 * @Author:HE
 * @Date:Created in 18:16 2023/4/6
 * @Description:
 */

public class CaptchaProvider {
    public static DefaultKaptcha getDefaultKaptcha() {
        DefaultKaptcha defaultKaptcha = new DefaultKaptcha();
        Properties properties = new Properties();
//        边框
        properties.setProperty("kaptcha.border", "yes");
//
        properties.setProperty("kaptcha.border.color", "blue");
//        文本颜色
        properties.setProperty("kaptcha.textproducer.font.color", "black");
////        干扰颜色
//        properties.setProperty("kaptcha.noise.color", "blue");
        properties.setProperty("kaptcha.noise.impl","com.google.code.kaptcha.impl.NoNoise");

//        验证码宽度
        properties.setProperty("kaptcha.image.width", "110");
//        验证码高度
        properties.setProperty("kaptcha.image.height", "40");
//        文字大小
        properties.setProperty("kaptcha.textproducer.font.size", "34");

        properties.setProperty("kaptcha.session.key", "code");
//        文本长度
        properties.setProperty("kaptcha.textproducer.char.length", "4");
//        背景颜色
        properties.setProperty("kaptcha.background.clear.from","white");
//        字体
        properties.setProperty("kaptcha.textproducer.font.names","Arial,Courier");
        Config config = new Config(properties);
        defaultKaptcha.setConfig(config);
        return defaultKaptcha;
    }
}
