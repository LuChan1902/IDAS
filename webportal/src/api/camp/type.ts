export interface CampListQuery {
    name: string;
  }

export interface CampListinfo {
    id:number;
    campId:number;
    campName:string;
    startTime:string;
    endTime:string;
    startShot:string;
    endShot:string;
    camShotSum:number;
    camNumber:string;
    staId:number;
}

export interface DashBoardInfo {
  camId:string;
  staName:string;
  ac:string;
  sig:string;
  mds:string;
  self:string;
  mdsonline:string;
  udaonline:string;
  gateonline:string;
  usersum:string;
  storagesum:string,
  storageused:string,
  storageavail:string,
  storagerate:string,
}

