<template>
    <div class="app-container"> 
      <el-form :inline="true" style="position: relative; left: 8%;">
      <el-form-item label="SelfDAQ Data System Name:">
        <el-select
              v-model="searchOptions.sysId"
              style="width: 200px"
              placeholder="selfdaq system select"
              clearable
              @change="handleQuery()"
              @keyup.enter="handleQuery()"
          >
          <el-option :value="1" label="Camera1" />
          <el-option :value="2" label="Camera2" />
          <el-option :value="3" label="SelfDAQ" />
        </el-select>
        <!-- <el-button type="primary" :icon="Search" @click="handleQuery0()">Camera1</el-button>
        <el-button type="primary" :icon="Search" @click="handleQuery1()">Camera2</el-button>
        <el-button type="primary" :icon="Search" @click="handleQuery2()">SelfDAQ</el-button> -->
      </el-form-item>
    </el-form> 
        <el-table
          :data="daqList"
            highlight-current-row
            border
            fit
          >
          <el-table-column label="Sys_Name" prop="sysName" align="center" />
            <el-table-column label="Shotname" prop="sysShotname" width="120" align="center"/>
            <el-table-column label="Datasize" width="120" align="center">
              <template v-slot="{row}">
                <span class="link-type">{{ row.datasize }} TB</span>
              </template>
            </el-table-column>
            <el-table-column label="NET" prop="sysNet" align="center" width="110"/>
            <el-table-column label="OS" prop="sysOs" align="center"/>
            <el-table-column label="IP" prop="sysIp" align="center" />
            <el-table-column label="Agreement" prop="sysAgreement" align="center"/>
            <el-table-column label="Department" prop="sysDepartment" align="center" />
            <el-table-column label="LeaderName" prop="sysLeaderName" align="center"  width="120"/>
            <el-table-column label="LeaderMail" prop="sysLeaderMail" align="center" width="200"/>
            <el-table-column label="LeaderMobile" prop="sysLeaderMobile" align="center" width="120"/>
            <el-table-column label="Ac Time" prop="ctime" align="center"  />
          </el-table>
    </div>
</template>
<script setup lang="ts">
import { onMounted, reactive, ref, toRefs } from 'vue';
import { Search, ArrowLeft,ArrowRight,Refresh} from '@element-plus/icons-vue';
import { Column, ElForm, ElMessage, ElMessageBox, TableV2FixedDir } from 'element-plus';
import { da } from 'element-plus/es/locale';
import { OtherStorageInfo, SelfDaqSearchInfo } from '@/api/storageinfo/type';
import { getSelfInfo } from '@/api/storageinfo';
const state = reactive({
ids: [] as number[],
loading: true,
// 非单个禁用
single: true,
// 非多个禁用
multiple: true,
//   构建实体
daqList:[] as OtherStorageInfo[],
searchOptions:{} as SelfDaqSearchInfo,
dialog: {
  visible: false,
} as DialogType,
});
const { loading, daqList,dialog,searchOptions} =
toRefs(state);
/**
* 获取selfDaq
*/
function handleQuery() {
  getSelfInfo(state.searchOptions.sysId).then((data) => {
      state.daqList = data.data;
  })
}
onMounted(() => {
  handleQuery()
});
</script>