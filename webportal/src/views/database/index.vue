<template>
    <div class="dashboard-container">
      <el-form :model="state.queryinfo" :inline="true" style="position: relative; left: 8%;top: 15px;">
        <el-form-item label="Function:">
          <el-select
            v-model="searchOptions.funId"
                placeholder="count Method"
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
        <el-form-item label="Tree:">  
            <el-select
                v-model="searchOptions.subId"
                placeholder="Tree"
                clearable
                style="width: 200px"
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
        <el-form-item label="SigName:" prop="signame">
          <el-input
            v-bind:readOnly="searchOptions.signame"
            :disabled="true"
            placeholder="Please input signame"
            v-model="searchOptions.signame"
          />
        </el-form-item>
      </el-form>
      <div class="statistics">
        <el-row>
          <el-col :span="4">
              <el-badge class="fw-b">Statistical information</el-badge>
            </el-col>
            <el-col :span="6">
              <div class="card-panel-text">Datainfo Sum : {{ storageinfoSum }} TB</div>
            </el-col>
            <el-col :span="6">
              <div class="card-panel-text">Total file count : {{ fileSum }}</div>
            </el-col>
            <el-col :span="6">
              <div class="card-panel-text">Valid shot Sum : {{ shotSum }}</div>
            </el-col>
          </el-row>
      </div>

      <div class="chart-container">
        <ShotCount
            id="shotCount"
            :search-options="searchOptions"
            height="90%" width="100%"
        />
    </div> 
  </div>     
</template>
<script lang="ts">
import ShotCount, { CountByDayData } from './shotcount/ShotCount.vue';
import { any } from 'vue-types';
export default {
  name: 'storage',
  components:{
    ShotCount,
  },
  data(){
    return{
      options0:[
        {label: "Count By Year",value: "1"},
        {label: "Count By Month",value: "2"},
        {label: "Count By Day",value: "3"},
        {label: "Count By Shot",value: "4"},
        {label: "Count By Campign",value: "5"},
      ],
      options1:[
        {label: "east",value: "1"},
        {label: "east_1",value: "2"},
      ],
      storageinfoSum:'',
      fileSum:'',
      shotSum:'',
      searchOptions: { funId: '', subId: '',signame:'' } // 存储下拉选框的选项值的对象
    }
  },
  methods:{
    handleQuery(){
      state.queryinfo.funId = this.searchOptions.funId == ''|| this.searchOptions.funId == null ? 1:this.searchOptions.funId
      state.queryinfo.subId = this.searchOptions.subId == '' || this.searchOptions.subId == null ? 0:this.searchOptions.subId
      state.queryinfo.signame = this.searchOptions.signame
      getStorageStatics(state.queryinfo).then((data) => {
        this.storageinfoSum = data.data.size_sum
        this.fileSum = data.data.f_count.toString()
        this.shotSum = data.data.s_count.toString()
      })
    }
  },
  mounted() {
    this.handleQuery();
  }
};
const state = reactive({
  queryinfo:{} as StorageQueryInfo,
  storageinfodata:{} as CountByDayData,
});
</script>
<script setup lang="ts">
import { Search, ArrowLeft,ArrowRight,Refresh} from '@element-plus/icons-vue';
import { reactive ,ref} from 'vue';
import { ElForm } from 'element-plus';
import { t } from '@wangeditor/editor';
import { getStorageStatics } from '@/api/storageinfo';
import { StorageQueryInfo } from '@/api/storageinfo/type';
const queryFormRef = ref(ElForm);
</script>

<style lang="scss" scoped>

  .statistics{
    position: relative;
    top: 10px;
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