export interface StorageInfo {
    id:string;
    activeShot: string;
    fsizeSum:string;
    shot: string;
}

export interface StorageQueryInfo {
    funId:Object;
    subId:Object;
    signame:string;
}

export interface OtherSysQueryInfo {
    funId:Object;
    treeId:Object;
    subtreeId:Object;
}
export interface StorageSummary {
    f_count:number;
    s_count:number;
    size_sum:string;
}
/* 
    相机存储数据
*/
export interface OtherStorageInfo {
    id:number;
    sysName:string;
    sysShotname:string;
    sysNet:string;
    sysOs:string;
    sysIp:string;
    sysAgreement:string;
    sysDepartment:string;
    sysLeaderName:string;
    sysLeaderMail:string;
    sysLeaderMobile:string;
    sysStatus:string;
    sysComment:string;
    datasize:number;
    ctime:string;
}

export interface SelfDaqSearchInfo{
    sysId: number | undefined;
}

export interface selfdaqinfo {
    selfdaqIdx:number;
    selfdaqName:string;
}

export interface mdsTreelist {
    tree_id:string;
    tree_name:string;
    tree_size:string;
    tree_desc:string;
    ctime:string;
}

export interface serverStorageInfo {
    storageName:string;
    storageDesc:string;
    storageModel:string;
    storageIp:string;
    storageMount:string;
    sizeSum : number;
    usedSum:number;
    availSum:number;
    storageRate:number;
    storageType:string;
    ctime:string,
}