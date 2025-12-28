/**
 * 查询参数
 */
export interface LogbookQuery {
    shot: number;
  }
export interface LogbookTopInfo{
  title:string;
  value:string;
}
export interface LogbookTop{
  treeid:number;
  treeshot: string;
  pcrl01: string;
  pcrl02:string;
  ip:string;
  iv:string;
  malCondition:string;
  density: string;
  shotLen: string;
  shotSummary:string;
  shotType:string;
  summaryName:string
  currTime: string;
}