import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { ListInfoQuery, listinfo, pcstree } from './type';


export function getDiagList(): AxiosPromise<listinfo[]> {
    return request({
      url: '/IDAS-Campaigninfo/listinfo/diag/getall',
      method: 'get',
    });
}

export function getDiagByName(name: string): AxiosPromise<listinfo[]> {
  return request({
    url: '/IDAS-Campaigninfo/listinfo/diag/camByname?name='+name,
    method: 'get',
  });
}
//更新列表
export function updateDiag():AxiosPromise<string>{
  return request({
    url: '/IDAS-Campaigninfo/listinfo/diag/updateList',
    method: 'get',
  });
}

// 更新某一个diag信息
export function updateDiagInfo(data:listinfo):AxiosPromise<string>{
  return request({
    url: '/IDAS-Campaigninfo/listinfo/diag/updatebyId',
    method: 'put',
    data:data
  });
}

export function getDiagById(id:number):AxiosPromise<listinfo>{
  return request({
    url: '/IDAS-Campaigninfo/listinfo/diag/getDiagId/'+id,
    method: 'get',
  });
}


export function getpcsTree():AxiosPromise<pcstree[]>{
  return request({
    url: '/IDAS-experimentInfo/info/getTreeT',
    method: 'get',
  });
}

export function getpcsSignalInfo(queryInfo:ListInfoQuery):AxiosPromise<listinfo[]>{
  return request({
    url: '/IDAS-experimentInfo/info/getsigByid',
    method: 'post',
    data:queryInfo
  });
}


export function getNewPort():AxiosPromise<string>{
  return request({
    url: '/IDAS-experimentInfo/info/treeShot',
    method: 'post',
  });
}

export function getStaticNumber(queryInfo:ListInfoQuery):AxiosPromise<number>{
  return request({
    url: '/IDAS-experimentInfo/info/getStatic',
    method: 'post',
    data:queryInfo,
  });
}
/**
 * 炮号图坐标
 */
export function getCoord():AxiosPromise<number[][]>{
  return request({
    url: '/IDAS-experimentInfo/coord/shotcoord',
    method: 'get',
  });
}

export function getActiveShotSum():AxiosPromise<string>{
  return request({
    url: '/IDAS-experimentInfo/filesize/activate',
    method: 'post',
  });
}

export function getSignalcountInfo(): AxiosPromise<Record<string, number>> {
  return request({
    url: '/IDAS-experimentInfo/info/pig',
    method: 'post',
  });
}