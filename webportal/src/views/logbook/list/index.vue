<template>
    <div class="app-container">  
      <!-- 搜索表单
    <el-form ref="queryFormRef" :model="state.queryshot" :inline="true">
      <el-form-item prop="shot">
        <el-input
          v-model="state.queryshot.shot"
          placeholder="shot number"
          clearable
          @keyup.enter="handleQuery(state.queryshot.shot)"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" :icon="Search" @click="handleQuery(state.queryshot.shot)">搜索</el-button>
          <el-button type="success" :icon="ArrowLeft" @click="handleQuery(--curport)">上一炮</el-button>
        <el-button type="success" :icon="ArrowRight" @click="handleQuery(++curport)">下一炮</el-button>
        <el-button :icon="Refresh" @click="resetQuery()">重置</el-button>
      </el-form-item>
    </el-form>
      数据表格 -->
      <!-- <el-table
       :data="logbookList"
        highlight-current-row
        border
      >
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="Logbook Info Key" prop="title" />
        <el-table-column label="Logbook Info Value" prop="value" />
      </el-table> -->
    </div>
  </template>

<!-- <script setup lang="ts">
import { onMounted, reactive, ref, toRefs } from 'vue';
import {
  getLogbookByShot,
    getLogbookTop
} from '@/api/logbook';
import { LogbookQuery, LogbookTopInfo } from '@/api/logbook/types';
import { Search, ArrowLeft,ArrowRight,Refresh} from '@element-plus/icons-vue';
import { ElForm, ElMessage, ElMessageBox } from 'element-plus';
const state = reactive({
  queryshot:{} as LogbookQuery,
  loading: true,
  // 非单个禁用
  single: true,
  // 非多个禁用
  multiple: true,
//   构建实体
  logbookList:[] as LogbookTopInfo[],
  total: 0,
});
const queryFormRef = ref(ElForm);
const { total,  loading, logbookList,} =
  toRefs(state);
let curport: number;
function handleQuery(port:number) {
  curport = port
  state.logbookList = [];
  getLogbookByShot(port).then(({ data }) => {
    data.pcrl01 = (data.pcrl01 == null || data.pcrl01 == "" || data.pcrl01 == '0.0') ? "N/A" : data.pcrl01 += "KA"
    data.pcrl02 = (data.pcrl02 == null || data.pcrl02 == "" || data.pcrl02 == '0.0') ? "N/A" : data.pcrl02 += "KA"
		data.density = (data.density == null || data.density == "" || data.density == '0.0') ? "N/A" : data.density += "E+19/m3"
		data.shotLen = (data.shotLen == null || data.shotLen == "" || data.shotLen == '0.0') ? "N/A" : data.shotLen += "S"
    data.iv = (data.iv == null || data.iv == "" || data.iv == '0.0') ? "N/A" : data.iv += "A"
    data.shotSummary = (data.shotSummary == null || data.shotSummary == "" || data.shotSummary == '0.0') ? "N/A" : data.shotSummary
    state.logbookList.push(
					{title:"shot#",value:data.treeshot},
					{title:"Paluse",value:data.shotLen},
					{title:"IP",value:data.pcrl01},
					{title:"IP+IV",value:data.pcrl02},
					{title:"Ne",value:data.density},
					{title:"It",value:data.iv},
					{title:"Status",value:data.malCondition},
					{title:"Time",value:data.currTime},
          {title:"Shot Summary",value:data.shotSummary}
				)
        console.log(state.logbookList)
  });
}

function resetQuery() {
  queryFormRef.value.resetFields();
  getLogbookTopInfo();
}

function getLogbookTopInfo() {
  state.logbookList = [];
  getLogbookTop().then(({ data }) => {
    curport = data.treeshot
    data.pcrl01 = (data.pcrl01 == null || data.pcrl01 == "" || data.pcrl01 == '0.0') ? "N/A" : data.pcrl01 += "KA"
    data.pcrl02 = (data.pcrl02 == null || data.pcrl02 == "" || data.pcrl02 == '0.0') ? "N/A" : data.pcrl02 += "KA"
		data.density = (data.density == null || data.density == "" || data.density == '0.0') ? "N/A" : data.density += "E+19/m3"
		data.shotLen = (data.shotLen == null || data.shotLen == "" || data.shotLen == '0.0') ? "N/A" : data.shotLen += "S"
    data.iv = (data.iv == null || data.iv == "" || data.iv == '0.0') ? "N/A" : data.iv += "A"
    data.shotSummary = (data.shotSummary == null || data.shotSummary == "" || data.shotSummary == '0.0') ? "N/A" : data.shotSummary
    state.logbookList.push(
					{title:"shot#",value:data.treeshot},
					{title:"Paluse",value:data.shotLen},
					{title:"IP",value:data.pcrl01},
					{title:"IP+IV",value:data.pcrl02},
					{title:"Ne",value:data.density},
					{title:"It",value:data.iv},
					{title:"Status",value:data.malCondition},
					{title:"Time",value:data.currTime},
          {title:"Shot Summary",value:data.shotSummary}
				)
  });
}

onMounted(() => {
  getLogbookTopInfo();
});
</script> -->
