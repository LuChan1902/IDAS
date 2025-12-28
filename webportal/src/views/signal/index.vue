<template>
      <div class="app-container">
         <!-- 搜索表单 -->
         <el-form ref="queryFormRef" :model="state.queryinfo" :inline="true" style="position: relative; left: 8%;">
        <!-- prop必须是queryinfo.后面的，最后一个单词才行 -->
        <el-form-item prop="name">
          <el-input
            v-model="state.queryinfo.name"
            placeholder="Signal name"
            clearable
            @keyup.enter="handleQuery()"
          />
        </el-form-item>
        <el-form-item prop="idx">
            <el-select
                v-model="state.queryinfo.idx"
                placeholder="Signal Group"
                clearable
                style="width: 200px"
                class="filter-item"
                @change="handleQuery()"
                @keyup.enter="handleQuery()"
            >
            <el-option
                v-for="item in pcstree"
                :key="item.treename"
                :label="item.treename"
                :value="item.treeIdx"
            />
            </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" :icon="Search" @click="handleQuery()">SELECT</el-button>
          <el-button :icon="Refresh" @click="resetQuery">RESET</el-button>
        </el-form-item>    
      </el-form>
      <div class="statistics">
        <el-row>
          <el-col :span="4">
              <el-badge class="fw-b">Statistical information</el-badge>
            </el-col>
            <el-col :span="6">
              <div class="card-panel-text">Signal Sum :{{ state.signalSum }}</div>
            </el-col>
          </el-row>
      </div>
    <div style="width: 100%; height: 800px">
          <el-auto-resizer>
            <template #default="{ height, width }">
              <el-table-v2
                :columns="columns"
                :data="sigList"
                :width="width"
                :height="height"
                fixed
              />
            </template>
          </el-auto-resizer>
    </div>
  </div> 
</template>
<script setup lang="tsx">
import { onMounted, reactive, ref, toRefs } from 'vue';
import { Search, ArrowLeft,ArrowRight,Refresh} from '@element-plus/icons-vue';
import { Column, ElForm, ElMessage, ElMessageBox, TableV2FixedDir } from 'element-plus';
import { da } from 'element-plus/es/locale';
import { listinfo, ListInfoQuery ,pcstree} from '@/api/signalinfo/type';
import { getpcsSignalInfo, getpcsTree, getStaticNumber } from '@/api/signalinfo';
import { number } from 'echarts';
const columns:Column<any>[]=[
    {
      key:"signame",
      dataKey:"signame",
      title:"Signame",
      width:250,
      align: 'center',
    },
    {
      key:"treename",
      dataKey:"treename",
      title:"Treename",
      width:250,
      align: 'center',
    },
    {
      key:"memo",
      dataKey:"memo",
      title:"Memo",
      width:250,
      align: 'center',
    },
    {
      key:"sigPos",
      dataKey:"sigPos",
      title:"SigPos",
      width:200,
      align: 'center',
    },
    {
      key:"sigunit",
      dataKey:"sigunit",
      title:"Sigunit",
      width:250,
      align: 'center',
    },
    {
      key:"createTime",
      dataKey:"createTime",
      title:"CreateTime",
      width:300,
      align: 'center',
    },
  ]
const state = reactive({
  ids: [] as number[],
  queryinfo:{} as ListInfoQuery,
  loading: true,
  // 非单个禁用
  single: true,
  // 非多个禁用
  multiple: true,
//   构建实体
  sigList:[] as listinfo[],
  dialog: {
    visible: false,
  } as DialogType,
  pcstree:[] as pcstree[],
  signalSum:'',
});
const dataFormRef = ref(ElForm); // 弹窗表单
const queryFormRef = ref(ElForm);
const { loading, sigList,dialog,pcstree} =
  toRefs(state);

function resetQuery() {
  queryFormRef.value.resetFields();
  getPcsTree()
}
/**
 * 获取pcstree
 */
function getPcsTree() {
    getpcsTree().then((data)=>{
        state.pcstree = data.data
    })
}
/**
 * 查询
 */
 function handleQuery() {
    getpcsSignalInfo(state.queryinfo).then((data) => {
        state.sigList = data.data
    })
    getStaticNumber(state.queryinfo).then((data) => {
      state.signalSum = data.data.toString()
    })
    getPcsTree()
}
onMounted(() => {
    getPcsTree()
    handleQuery()
});
</script>

<style lang="scss" scoped>
  .statistics{
    position: relative;
    // top: 15px;
    padding:10px  0 0  8%;
    margin-bottom: 0px;
    // box-shadow: var(--el-box-shadow-light);
    // border-radius: var(--el-card-border-radius);
    border: 1px solid var(--el-card-border-color);
}
.fw-b {
    font-weight:bolder;
  }
</style>