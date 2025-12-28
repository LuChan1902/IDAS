<template>
    <div class="app-container">  
        <!-- 搜索表单 -->
        <!-- <el-form ref="queryFormRef" :model="state.queryinfo" :inline="true">
          <el-form-item>
          <el-button type="primary" :icon="Refresh" @click="updateDiagList()">Update Diag</el-button>
        </el-form-item> -->
          <!-- prop必须是queryinfo.后面的，最后一个单词才行 -->
          <!-- <el-form-item prop="name">
            <el-input
              v-model="state.queryinfo.name"
              placeholder="CampaignInfo name"
              clearable
              @keyup.enter="handleQuery(state.queryinfo.name)"
            />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" :icon="Search" @click="handleQuery(state.queryinfo.name)">SELECT</el-button>
            <el-button :icon="Refresh" @click="resetQuery">RESET</el-button>
          </el-form-item> -->
        <!-- </el-form> -->

        <!-- table 大数据量table，使用Virtualized Table 虚拟化表格，强制性规定列表需要设置number型的宽度-->
        <!-- <div style="width: 100%; height: 800px">
          <el-auto-resizer>
            <template #default="{ height, width }">
              <el-table-v2
                :columns="columns"
                :data="diaglist"
                :width="width"
                :height="height"
                fixed
              />
            </template>
          </el-auto-resizer>
        </div> -->
        <!-- 修改表单 -->
        <!-- <el-dialog
            :title="dialog.title"
            v-model="dialog.visible"
            width="600px"
            append-to-body
            @close="closeDialog"
        >
          <el-form
            ref="dataFormRef"
            :model="formData"
            label-width="100px"
          >
          <el-form-item label="SignalName" prop="signalName">
              <el-input v-bind:readOnly="formData.signalName" :disabled="true" v-model="formData.signalName"/>
          </el-form-item>
          <el-form-item label="SignalUnit" prop="signalUnit">
              <el-input v-bind:readOnly="formData.signalUnit" :disabled="true" v-model="formData.signalUnit"/>
          </el-form-item>
          <el-form-item label="SignalRate" prop="sampleRate">
              <el-input v-bind:readOnly="formData.sampleRate" :disabled="true" v-model="formData.sampleRate"/>
          </el-form-item>
          <el-form-item label="Location" prop="location">
              <el-input v-bind:readOnly="formData.location" :disabled="true" v-model="formData.location"/>
          </el-form-item>
          <el-form-item label="CreateTime" prop="createTime">
              <el-input v-bind:readOnly="formData.createTime" :disabled="true" v-model="formData.createTime"/>
          </el-form-item>
          <el-form-item label="Comment" prop="comment">
              <el-input v-model="formData.comment"/>
          </el-form-item>
          </el-form>
          <template #footer>
            <div class="dialog-footer">
              <el-button type="primary" @click="submitForm">Submit</el-button>
              <el-button @click="closeDialog">Cancel</el-button>
            </div>
          </template>
    </el-dialog> -->
  </div>
  </template>
  <!-- <script lang="tsx" setup>
  import { onMounted, reactive, ref, toRefs } from 'vue';
  import { ListInfoQuery,listinfo } from '@/api/diag/type';
  import {getDiagList ,getDiagByName,updateDiag, getDiagById, updateDiagInfo} from '@/api/diag';
  import { Search, ArrowLeft,ArrowRight,Refresh} from '@element-plus/icons-vue';
  import { ElForm, ElMessage, ElMessageBox ,Column, TableV2FixedDir, ElButton} from 'element-plus';
  const state = reactive({
    ids: [] as number[],
    queryinfo:{} as ListInfoQuery,
    loading: true,
    // 非单个禁用
    single: true,
    // 非多个禁用
    multiple: true,
  //   构建实体
    diaglist:[] as listinfo[],
    dialog: {
    visible: false,
  } as DialogType,
  formData:{} as listinfo,
  });
  const queryFormRef = ref(ElForm);
  const { loading, diaglist,dialog,formData} =
    toRefs(state);

  const dataFormRef = ref(ElForm); // 弹窗表单
  const columns:Column<any>[]=[
    {
      key:"id",
      dataKey:"id",
      title:"ID",
      width:100,
      fixed: TableV2FixedDir.LEFT,
      align: 'center',
    },
    {
      key:"signalName",
      dataKey:"signalName",
      title:"SignalName",
      width:250,
      align: 'center',
    },
    {
      key:"signalUnit",
      dataKey:"signalUnit",
      title:"SignalUnit",
      width:200,
      align: 'center',
    },
    {
      key:"signalRate",
      dataKey:"sampleRate",
      title:"SignalRate",
      width:200,
      align: 'center',
    },
    {
      key:"location",
      dataKey:"location",
      title:"Location",
      width:200,
      align: 'center',
    },
    {
      key:"createTime",
      dataKey:"createTime",
      title:"CreateTime",
      width:300,
      align: 'center',
    },
    {
      key:"comment",
      dataKey:"comment",
      title:"Comment",
      width:300,
      align: 'center',
    },
    {
    key: 'operations',
    title: 'Operations',
    cellRenderer: (data) => (
      <>
        <ElButton type="primary" link onClick={() => handleUpdate(data)}>EDIT</ElButton>
      </>
    ),
    width: 100,
    align: 'center',
    
  },
  ]
  function getAllDiagList(){
    getDiagList().then(({data})=>{
          state.diaglist = data
      })
  }
  function handleQuery(name:string) {
    getDiagByName(name).then(({data})=>{
      state.diaglist = data
    })
  }
  function resetQuery() {
    queryFormRef.value.resetFields();
    getAllDiagList();
  }
  onMounted(() => {
    getAllDiagList();
  });

function updateDiagList(){
  updateDiag().then(({data})=>{
    ElMessage.success(data);
  })
  getAllDiagList();
}

function submitForm() {
  dataFormRef.value.validate((valid: any) => {
    if (valid) {
      const diagId = state.formData.id;
      if (diagId) {
        // update接口
        updateDiagInfo(state.formData).then(({data})=>{
          ElMessage.success(data);
          closeDialog();
          getAllDiagList();
        })
      } else {
        ElMessage.success('误操作');
      }
    }
  });
}
/**
 * 关闭弹窗
 */
function closeDialog() {
  dialog.value.visible = false;
  dataFormRef.value.resetFields();
  dataFormRef.value.clearValidate();
}
const handleUpdate = (data: { rowData: { id: any; }; }) => {
  dialog.value = {
    title: 'Update Comment',
    visible: true,
  };
  const diagId = data.rowData.id || state.ids;
  getDiagById(diagId).then(({data}) => {
    formData.value = data;
  })
};

  </script>
   -->