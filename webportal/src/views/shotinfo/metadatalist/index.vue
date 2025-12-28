<template>
  <div class="app-container">
  <div style="width: 100%; ">
    <el-table :data="shotList"   @sort-change="changeSort" style="width: 100%">
      <el-table-column  :sortable="custom" prop="treeshot" label="ShotNo" />
      <el-table-column :sortable="custom"  prop= "shot_len" label="Pulse">
        <template v-slot="{row}" >
          <span>{{ row.shot_len }} S</span>
        </template>
      </el-table-column>
      <el-table-column :sortable="custom"  prop= "pcrl01" label="IP">
        <template v-slot="{row}" >
          <span>{{ row.pcrl01 }} KA</span>
        </template>
      </el-table-column>
      <el-table-column :sortable="custom"  prop= "pcrl02" label="IP+IV">
        <template v-slot="{row}" >
          <span>{{ row.pcrl02 }} KA</span>
        </template>
      </el-table-column>
      <el-table-column :sortable="custom"  prop= "density" label="Ne">
        <template v-slot="{row}" >
          <span>{{ row.density }} E+19/m3</span>
        </template>
      </el-table-column>
      <el-table-column :sortable="custom"  prop= "iv" label="It">
        <template v-slot="{row}" >
          <span>{{ row.iv}} A</span>
        </template>
      </el-table-column>
      <el-table-column prop="mal_condition" label="Status" />
      <el-table-column :sortable="custom" prop="curr_time" label="Ctime"  />
      <el-table-column prop="signal_num" label="SignalNum" />
      <el-table-column fixed="right" label="Operations" width="100">
        <template #default="scope">
          <el-button link type="primary" size="small" @click="handleEdit(scope.row)">Detail</el-button>
        </template>
    </el-table-column>
  </el-table>
  </div>
  <div class="demo-pagination-block">
      <el-pagination
        v-model:current-page="currentPage"
        v-model:page-size="pageSize"
        :small="small"
        :disabled="disabled"
        :background="background"
        layout="total, prev, pager, next, jumper"
        :total="totalRecords"
        @current-change="handleCurrentChange"
      />
    </div> 
</div>

</template>
<script setup lang="tsx">
import { onMounted, reactive, ref, toRefs } from 'vue';
import { Search, ArrowLeft,ArrowRight,Refresh} from '@element-plus/icons-vue';
import { Column, ElForm, ElMessage, ElMessageBox, SortBy, TableColumnCtx, TableV2FixedDir, TableV2SortOrder } from 'element-plus';
import { da } from 'element-plus/es/locale';
import { number } from 'echarts';
import { shotinfolist } from '@/api/shotinfo/type';
import { getPagesum, getShotlistinfo } from '@/api/shotinfo';
import { custom } from 'vue-types';
const state = reactive({
ids: [] as number[],
loading: true,
// 非单个禁用
single: true,
// 非多个禁用
multiple: true,
//   构建实体
shotList:[] as shotinfolist[],
orderFun:'treeid',
propFun:'descending',
totalRecords:{} as number,
});
const dataFormRef = ref(ElForm); // 弹窗表单
const queryFormRef = ref(ElForm);
const { loading, shotList,totalRecords,orderFun,propFun} = toRefs(state);
const currentPage = ref(1);
const pageSize = ref(100)
const small = ref(false);
const background = ref(false);
const disabled = ref(false);
const handleCurrentChange = (val: number) => {
  getShotList(val,state.orderFun,state.propFun)
}
/**
 * edit 查看数据详情函数
*/
const handleEdit = (row: shotinfolist) => {
  console.log(row.treeshot)
}
/**
  * 表格排序事件处理函数
  * 需要传输查询方式和查询列名，通过后端处理数据，接口待修改
*/
function changeSort (val: any) {
  // 参数放反了，val里面的order是升序或降序，prop才是排序元素
  if(val.order == null || val.order == "null" || val.order == ''){
    state.orderFun = "treeid"
    state.propFun = "descending"
  }else{
    state.orderFun = val.prop
    state.propFun = val.order
  }
  getShotlistinfo(1,state.orderFun,state.propFun).then((data)=>{
      state.shotList = data.data
  })
}

/**
* 获取shotList
* 先获取pageid然后渲染page组件，然后默认pageid = 1，请求shotlist，pageid改变时更新请求，不再使用大表格
*/

function getShotList(pageId:number,orderFun:string,propFun:string) {
  getShotlistinfo(pageId,orderFun,propFun).then((data)=>{
      state.shotList = data.data
  })
}
function pageRecords(){
  getPagesum().then((data)=>{
    state.totalRecords = data.data
  })
}
/**
* 查询
*/
onMounted(() => {
  pageRecords()
  getShotList(1,state.orderFun,state.propFun)
});
</script>

<style lang="scss" scoped>
.statistics{
  padding:10px  0 0  8%;
  margin-bottom: 0px;
  border: 1px solid var(--el-card-border-color);
}
.fw-b {
  font-weight:bolder;
}
.demo-pagination-block + .demo-pagination-block {
    margin-top: 10px;
  }
  .demo-pagination-block .demonstration {
    margin-bottom: 16px;
  }
</style>