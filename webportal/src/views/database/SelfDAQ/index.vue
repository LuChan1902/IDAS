<template>
  <div class="dashboard-container">
    <el-form :inline="true" style="position: relative; left: 8%;top: 15px;">
      <el-form-item label="Function:">
        <el-select
          v-model="searchOptions.funId"
              placeholder="Count Method"
              clearable
              style="width: 200px"
              @change="handleQuery()"
              @keyup.enter="handleQuery()"
          >
          <el-option
            v-for="item in options0"
            :key="item.label"
            :label="item.label"
            :value="item.value" 
          ></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="Data Tree:">  
          <el-select
              v-model="searchOptions.treeId"
              placeholder="Data Tree"
              style="width: 200px"
              clearable
              @change="handleQuery()"
              @keyup.enter="handleQuery()"
          >
          <el-option
            v-for="item in options1"
            :key="item.label"
            :label="item.label"
            :value="item.value" 
          ></el-option>
          </el-select>
      </el-form-item>
      <el-form-item label="Data SubTree:">  
          <el-select
              v-model="searchOptions.subtreeId"
              placeholder="Data SubTree"
              style="width: 200px"
              clearable
              @change="handleQuery()"
              @keyup.enter="handleQuery()"
          >
          <el-option
            v-for="item in state.options2"
            :key="item.selfdaqName"
            :label="item.selfdaqName"
            :value="item.selfdaqIdx" 
          ></el-option>
          </el-select>
      </el-form-item>
      <el-form-item>
          <router-link to="/othersysinfo">
            <el-button type="info" :icon="Search">SelfDAQ System Data Info</el-button>
          </router-link>
      </el-form-item>
    </el-form>
    <div class="chart-container">
      <LineChart
          id="lineChart"
          :search-options="searchOptions"
          height="90%" width="100%"
      />
  </div> 
</div>     
</template>
<script lang="ts">
import LineChart from './linechart/LineChart.vue';
import { any } from 'vue-types';
export default {
name: 'storage',
components:{
  LineChart,
},
data(){
  return{
    options0:[
      {label: "Count By Day",value: "1"},
      {label: "Count By Campaign",value: "2"},
    ],
    options1:[
      {label: "Camera1",value: "1"},
      {label: "Camera2",value: "2"},
      {label: "SelfDAQ",value: "3"},
    ],

    // storageinfoSum:'',
    // fileSum:'',
    // shotSum:'',
    searchOptions: { funId: '', treeId: '',subtreeId:''} // 存储下拉选框的选项值的对象
  }
},
methods:{
  handleQuery(){
    state.queryinfo.funId = this.searchOptions.funId == ''|| this.searchOptions.funId == null ? 1:this.searchOptions.funId
    state.queryinfo.treeId = this.searchOptions.treeId == '' || this.searchOptions.treeId == null ? 0:this.searchOptions.treeId
    getSubTree(state.queryinfo.treeId)
    state.queryinfo.subtreeId = this.searchOptions.treeId == '' || this.searchOptions.treeId == null ? 0:this.searchOptions.treeId
  }
},
mounted() {
  this.handleQuery();
}
};
const state = reactive({
queryinfo:{} as OtherSysQueryInfo,
options2:[] as selfdaqinfo[],
});

function getSubTree(treeId: Object){
  getSelfDAQlist(treeId).then((data) =>{
    state.options2 = data.data
  })
}
</script>
<script setup lang="ts">
import { Search, ArrowLeft,ArrowRight,Refresh} from '@element-plus/icons-vue';
import { reactive ,ref} from 'vue';
import { ElForm } from 'element-plus';
import { t } from '@wangeditor/editor';
import { getSelfDAQlist, getStorageStatics } from '@/api/storageinfo';
import { OtherSysQueryInfo, selfdaqinfo, StorageQueryInfo } from '@/api/storageinfo/type';
const queryFormRef = ref(ElForm);


</script>

<style lang="scss" scoped>
.statistics{
  position: relative;
  top: 15px;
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