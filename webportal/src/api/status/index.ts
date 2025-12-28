import { Systemstatusinfo } from "./type";
import request from '@/utils/request';
import { AxiosPromise } from 'axios';

export function getSystemstatusinfo(): AxiosPromise<Record<string, number>> {
    return request({
      url: '/IDAS-experimentInfo/status/info',
      method: 'post',
    });
  }