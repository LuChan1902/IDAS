import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { shotinfolist } from './type';

export function getShotlistinfo(pageId:number,orderFun:string,propFun:string): AxiosPromise<shotinfolist[]> {
    return request({
      url: '/IDAS-experimentInfo/meta/shotlist',
      method: 'post',
      data:{pageId,orderFun,propFun}
    });
}

export function getPagesum(): AxiosPromise<number> {
  return request({
    url: '/IDAS-experimentInfo/meta/pagesum',
    method: 'get',
  });
}