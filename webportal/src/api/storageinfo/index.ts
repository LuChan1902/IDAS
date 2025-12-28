import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { OtherStorageInfo, OtherSysQueryInfo, StorageQueryInfo, StorageSummary, mdsTreelist, selfdaqinfo, serverStorageInfo } from './type';
import { DashBoardInfo } from '../camp/type';
/* 
mds数据系统访问接口
*/
export function getDashboard(): AxiosPromise<DashBoardInfo> {
    return request({
      url: '/IDAS-experimentInfo/camp/allinfo',
      method: 'get',
    });
}


export function findEastTreeTime(dateTime: string): AxiosPromise<string[]> {
  return request({
    url: '/IDAS-experimentInfo/filesize/find/time?dateTime='+dateTime,
    method: 'get',
  });
}

export function getStoragePoint(data:StorageQueryInfo): AxiosPromise<string[][]> {
  return request({
    url: '/IDAS-experimentInfo/filesize/getpoint',
    method: 'put',
    data:data
  });
}

export function getStorageStatics(data:StorageQueryInfo): AxiosPromise<StorageSummary> {
  return request({
    url: '/IDAS-experimentInfo/filesize/statics',
    method: 'put',
    data:data
  });
}
/* 
自采系统信息接口
*/
export function getSelfInfo(sysid:number | undefined): AxiosPromise<OtherStorageInfo[]> {
  return request({
    url: '/IDAS-experimentInfo/other/selfinfo',
    method: 'post',
    data:sysid,
  });
}
/* 
自采系统+camera系统图像点
*/
export function getSelfDAQPointInfo(data:OtherSysQueryInfo): AxiosPromise<string[][]> {
  return request({
    url: '/IDAS-experimentInfo/other/getpoint',
    method: 'put',
    data:data
  });
}
// 子树多选框内容
export function getSelfDAQlist(data:Object): AxiosPromise<selfdaqinfo[]> {
  return request({
    url: '/IDAS-experimentInfo/other/selfdaqlist?treeId='+data,
    method: 'get',
  });
}

// 数据流接口
export function getDatastream(): AxiosPromise<string[][]> {
  return request({
    url: '/IDAS-experimentInfo/datastream/all',
    method: 'get',
  });
}

export function getEASTstream(): AxiosPromise<string[][]> {
  return request({
    url: '/IDAS-experimentInfo/datastream/east',
    method: 'get',
  });
}

export function getOfflinestream(): AxiosPromise<string[][]> {
  return request({
    url: '/IDAS-experimentInfo/datastream/offline',
    method: 'get',
  });
}

export function getSelfDAQPigInfo(): AxiosPromise<Record<string, number>> {
  return request({
    url: '/IDAS-experimentInfo/other/pigInfo',
    method: 'get',
  });
}

export function getMDSPigInfo(): AxiosPromise<Record<string, number>> {
  return request({
    url: '/IDAS-experimentInfo/filesize/pig',
    method: 'post',
  });
}
// 
// 柱状图east数据接口
export function getEASTBarChartInfo(): AxiosPromise<number[]> {
  return request({
    url: '/IDAS-experimentInfo/datastream/eastbar',
    method: 'get',
  });
}

// mds tree list
export function getMdsTreelist(): AxiosPromise<mdsTreelist[]> {
  return request({
    url: '/IDAS-experimentInfo/filesize/table',
    method: 'post',
  });
}

// 服务器存储接口storageinfolist
export function getServerStoragelist(): AxiosPromise<serverStorageInfo[]> {
  return request({
    url: '/IDAS-experimentInfo/storage/info',
    method: 'post',
  });
}

export function getServerSummaryStorage(typeid:any): AxiosPromise<[]> {
  return request({
    url: '/IDAS-experimentInfo/storage/summary',
    method: 'post',
    data:typeid,
  });
}

export function getServerSummaryPig(): AxiosPromise<Record<string, Object>> {
  return request({
    url: '/IDAS-experimentInfo/storage/pig',
    method: 'post',
  });
}

export function getServerStorageList(typeid:any): AxiosPromise<Object[][]> {
  return request({
    url: '/IDAS-experimentInfo/storage/list',
    method: 'post',
    data:typeid,
  });
}
export function getServerdashList(): AxiosPromise<Object[][]> {
  return request({
    url: '/IDAS-experimentInfo/storage/dash',
    method: 'post',
  });
}
export function getServerStorageRateList(): AxiosPromise<number[]> {
  return request({
    url: '/IDAS-experimentInfo/storage/rate',
    method: 'post',
  });
}