import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { LogbookTop } from './types';

/**
 * 获取当前炮号最新信息
 */
export function getLogbookTop(): AxiosPromise<LogbookTop> {
    return request({
      url: '/IDAS-logbook/pcstree/findTop',
      method: 'get',
    });
}

/**
 * byshot查询
 */
export function getLogbookByShot(shot:number): AxiosPromise<LogbookTop> {
  return request({
    url: '/IDAS-logbook/pcstree/findByshot/'+ shot,
    method: 'get',
  });
}