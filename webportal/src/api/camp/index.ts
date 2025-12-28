import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { CampListinfo } from './type';


export function getCampList(): AxiosPromise<CampListinfo[]> {
    return request({
      url: '/IDAS-experimentInfo/camp/getall',
      method: 'get',
    });
}

export function updateCampById(data: CampListinfo): AxiosPromise<string>{
  return request({
    url: '/IDAS-experimentInfo/camp/updatebyId',
    method: 'put',
    data: data,
  });
}

export function getCampByInfoById(id: number): AxiosPromise<CampListinfo>{
  return request({
    url: '/IDAS-experimentInfo/camp/getCambyId/'+id,
    method: 'get',
  });
}

export function getCampMaxID(): AxiosPromise<string>{
  return request({
    url: '/IDAS-experimentInfo/camp/maxcamp',
    method: 'get',
  });
}


export function getTimeLine(): AxiosPromise<string[][]>{
  return request({
    url: '/IDAS-experimentInfo/camp/timeline',
    method: 'post',
  });
}

export function getShotinfo(): AxiosPromise<string[][]>{
  return request({
    url: '/IDAS-experimentInfo/camp/shotinfo',
    method: 'post',
  });
}

export function getcampPulse(): AxiosPromise<string[][]>{
  return request({
    url: '/IDAS-experimentInfo/camp/pulse',
    method: 'post',
  });
}

export function getcampIp(): AxiosPromise<string[][]>{
  return request({
    url: '/IDAS-experimentInfo/camp/ip',
    method: 'post',
  });
}