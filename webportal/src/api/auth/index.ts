import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { LoginForm, LoginResult, VerifyCode } from './types';

/**
 *
 * @param data {LoginForm}
 * @returns
 */
export function loginApi(data: LoginForm): AxiosPromise<LoginResult> {
  return request({
    url: '/IDAS-auth/oauth/token',
    method: 'post',
    params: data,
    headers: {
      Authorization: 'Basic SURBUy1hZG1pbjpJREFTT2F1dGgy', 
      // IDAS-desktop:IDAS Base64加密后的结果，或许应该修改成不固定的，
    },
  });
}


/**
 * 注销
 */
export function logoutApi() {
  return request({
    url: '/IDAS-auth/oauth/logout',
    method: 'delete',
  });
}

/**
 * 获取图片验证码
 */
export function getCaptcha(): AxiosPromise<VerifyCode> {
  return request({
    url: '/captcha?t=' + new Date().getTime().toString(),
    method: 'get',
  });
}
