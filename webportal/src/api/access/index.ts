import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { NodeData } from './type';

/* 
access users 信息接口【饼图】
*/
export function getInternalInfo(): AxiosPromise<Record<string, number>> {
    return request({
      url: '/IDAS-experimentInfo/access/internal',
      method: 'get',
    });
}
export function getExternalInfo(): AxiosPromise<Record<string, number>> {
    return request({
      url: '/IDAS-experimentInfo/access/external',
      method: 'get',
    });
}
/* 
access users 界面tab数据
*/
export function getUserTabInfo(): AxiosPromise<number[]> {
  return request({
    url: '/IDAS-experimentInfo/access/tab',
    method: 'get',
  });
}
/* 
access gate 界面tab数据
*/
export function getGateTabInfo(): AxiosPromise<NodeData[]> {
  return request({
    url: '/IDAS-experimentInfo/access/gate',
    method: 'get',
  });
}
export function getGatePigInfo(): AxiosPromise<Record<string, number>> {
  return request({
    url: '/IDAS-experimentInfo/access/gatepig',
    method: 'get',
  });
}

/* 
access cs 界面tab数据
*/
export function getCsTabInfo(): AxiosPromise<NodeData[]> {
  return request({
    url: '/IDAS-experimentInfo/access/cs',
    method: 'get',
  });
}
export function getCSPigInfo(): AxiosPromise<Record<string, number>> {
  return request({
    url: '/IDAS-experimentInfo/access/cspig',
    method: 'get',
  });
}
/* 
access mds 界面tab数据
*/
export function getMdsTabInfo(): AxiosPromise<NodeData[]> {
  return request({
    url: '/IDAS-experimentInfo/access/mds',
    method: 'get',
  });
}