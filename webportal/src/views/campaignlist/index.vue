<template>
  <div class="app-container">  
      <!-- 搜索表单 -->
      <el-form ref="queryFormRef" :model="state.queryinfo" :inline="true">
        <!-- prop必须是queryinfo.后面的，最后一个单词才行 -->
        <el-form-item prop="name">
          <el-input
            v-model="state.queryinfo.name"
            placeholder="CampaignInfo name"
            clearable
            @keyup.enter="handleQuery()"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" :icon="Search" @click="handleQuery()">SELECT</el-button>
          <el-button :icon="Refresh" @click="resetQuery">RESET</el-button>
        </el-form-item>
      </el-form>
        <!-- 数据表格 -->
        <el-table
        :data="campignlist"
          highlight-current-row
          border
          fit
        >
        <!-- <el-table-column label="ID" prop="id" align="center"  width="55" /> -->
          <el-table-column label="Camp Id" prop="camId" align="center"  width="100"/>
          <el-table-column label="CamP Number" prop="camNumber" align="center" />
          <el-table-column label="Camp Name" prop="campName" align="center" />
          <el-table-column label="StartShot" prop="startShot" align="center"/>
          <el-table-column label="EndShot" prop="endShot" align="center"/>
          <el-table-column label="StartTime" prop="startTime" align="center"/>
          <el-table-column label="EndTime" prop="endTime" align="center" />
          <el-table-column label="ShotSum" prop="camShotSum" align="center"/>
          <el-table-column label="Status" align="center" width="150">
          <template #default="scope">
            <el-tag v-if="scope.row.staId === 1" >END</el-tag>
            <!-- <el-tag v-if="scope.row.staId === 2" type="info">Short Term Maintenance</el-tag>
            <el-tag v-if="scope.row.staId === 3" type="warning">Test and Conditioning State</el-tag> -->
            <el-tag v-if="scope.row.staId === 2" type="success">Running</el-tag>
          </template>
        </el-table-column>
          <!-- <el-table-column label="Comment" prop="comment" align="center" /> -->
          <!-- <el-table-column label="Operation" align="left" width="200">
              <template #default="scope">
                <el-button
                  type="primary"
                  link
                  @click="handleUpdate(scope.row)"
                  >EDIT</el-button>
              </template>
            </el-table-column> -->
        </el-table>
</div>
</template>
<script setup lang="ts">
import { onMounted, reactive, ref, toRefs } from 'vue';
import {getCampByInfoById, getCampList, updateCampById} from '@/api/camp';
import { CampListQuery,CampListinfo } from '@/api/camp/type';
import { Search, ArrowLeft,ArrowRight,Refresh} from '@element-plus/icons-vue';
import { ElForm, ElMessage, ElMessageBox } from 'element-plus';
import { da } from 'element-plus/es/locale';
const state = reactive({
  ids: [] as number[],
  queryinfo:{} as CampListQuery,
  loading: true,
  // 非单个禁用
  single: true,
  // 非多个禁用
  multiple: true,
//   构建实体
  campignlist:[] as CampListinfo[],
  dialog: {
    visible: false,
  } as DialogType,
  formData:{} as CampListinfo,
});
const dataFormRef = ref(ElForm); // 弹窗表单
const queryFormRef = ref(ElForm);
const { loading, campignlist,dialog,formData} =
  toRefs(state);
function getAllCampignList(){
  getCampList().then(({data})=>{
        state.campignlist = data
    })
}

function resetQuery() {
  queryFormRef.value.resetFields();
  getAllCampignList();
}
/**
 * Update Comment
 **/
 async function handleUpdate(row: { [key: string]: any }) {
  dialog.value = {
    title: 'Update Comment',
    visible: true,
  };
  const campId = row.id || state.ids;
  getCampByInfoById(campId).then(({data}) => {
    formData.value = data;
  })
}


/**
 * 关闭弹窗
 */
 function closeDialog() {
  dialog.value.visible = false;
  dataFormRef.value.resetFields();
  dataFormRef.value.clearValidate();
}

/**
 * 表单提交
 */
 function submitForm() {
  dataFormRef.value.validate((valid: any) => {
    if (valid) {
      const campId = state.formData.id;
      if (campId) {
        // update接口
        updateCampById(state.formData).then(({data})=>{
          ElMessage.success(data);
          closeDialog();
          getAllCampignList();
        })
      } else {
        ElMessage.success('误操作');
      }
    }
  });
}
/**
 * 查询
 */
function handleQuery() {
    console.log(state.queryinfo)
}
onMounted(() => {
    getAllCampignList();
});
</script>
