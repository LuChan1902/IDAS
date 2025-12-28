<template>
  <div class="app-container">  
    <el-badge class="fw-b">Total Users</el-badge>
    <el-table 
      :data="userlist"
      style="margin-bottom: 20px"
      highlight-current-row
      show-summary
      border
      fit
    >
      <el-table-column label="Statistical type" prop="label" align="center"/>
      <el-table-column label="Online User Total" prop="key" align="center"/>
    </el-table>
    <el-badge class="fw-b">Gate Online</el-badge>
    <el-table 
      :data="gatelist"
      style="margin-bottom: 20px"
      highlight-current-row
      show-summary
      border
      fit
    >
      <el-table-column label="Statistical type" prop="label" align="center"/>
      <el-table-column label="Online User Total" prop="key" align="center"/>
    </el-table>
    <el-badge class="fw-b">MDSplus Online</el-badge>
    <el-table 
      :data="mdslist"
      style="margin-bottom: 20px"
      highlight-current-row
      show-summary
      border
      fit
    >
      <el-table-column label="Statistical type" prop="label" align="center"/>
      <el-table-column label="Online User Total" prop="key" align="center"/>
    </el-table>  
    <el-badge class="fw-b">CS Online</el-badge>
    <el-table 
      :data="udalist"
      style="margin-bottom: 20px"
      highlight-current-row
      show-summary
      border
      fit
    >
      <el-table-column label="Statistical type" prop="label" align="center"/>
      <el-table-column label="Online User Total" prop="key" align="center"/>
    </el-table>  
</div>
</template>
<script setup lang="ts">
import { onMounted, reactive, ref, toRefs } from 'vue';
import { AccessData } from './tablist/TabList.vue';
const state = reactive({
//   构建实体
  userlist:[] as AccessData[],
  mdslist:[] as AccessData[],
  gatelist:[] as AccessData[],
  udalist:[] as AccessData[],
});
const {userlist,mdslist,gatelist,udalist } =  toRefs(state);
const a = [
            { label: 'ASIPP Users ', key: '1200' },
            { label: 'External Users', key: '300' },
    ]
    const b = [
            { label: 'node1', key: '3' },
            { label: 'node2', key: '5' },
            { label: 'node3', key: '9' },
            { label: 'node4', key: '8' },
    ]
    const c = [
            { label: '204.12', key: '11' },
            { label: '10.97', key: '12' },
            { label: 'as01', key: '7' },
            { label: 'as02', key: '9' },
            { label: 'as03', key: '10' },
            { label: 'as04', key: '5' },
            { label: 'as05', key: '8' },
            { label: 'as06', key: '10' },
            { label: 'as07', key: '5' },
            { label: 'as08', key: '1' },
            { label: '204.42', key: '10' }
    ]
    const d = [
            { label: 'cs1', key: '12' },
            { label: 'cs2', key: '15' },
            { label: 'cs3', key: '12' },
            { label: 'cs4', key: '15' },
            { label: 'cs5', key: '12' },
            { label: 'cs6', key: '15' },
            { label: 'cs7', key: '12' },
            { label: 'cs8', key: '15' },
    ]
function getAllCampignList(){
  state.userlist = a;
  state.gatelist = b;
  state.mdslist = c;
  state.udalist = d;
}
onMounted(() => {
    getAllCampignList();
});
</script>
<style lang="scss" scoped>
.fw-b {
    font-weight:bolder;
    // font-size: 18px; 
    color: dodgerblue;
  }
</style>
<!-- <template>
    <div class="app-container"> 
    <el-tabs
      v-model="activeName"
      style="margin-top:15px"
      type="border-card"
    >
      <el-tab-pane
        v-for="item in tabMapOptions"
        :key="item.key"
        :label="item.label"
        :name="item.key"
      >
      <keep-alive>
        <TabList
          :access="activeName"
        />
      </keep-alive>
      </el-tab-pane>
    </el-tabs> 
    </div>
</template>
<script lang="ts">
import TabList from './tablist/TabList.vue';
export default {
  name: 'access',
  components:{
    TabList,
  },
  data(){
    return{
        tabMapOptions: [
            { label: 'Total Users', key: 'TU' },
            { label: 'Gate Online', key: 'GO' },
            { label: 'MDSplus Online', key: 'MO' },
            { label: 'Cs Online', key: 'CO' }
        ],
        activeName: 'TU',
    }
  },
}
</script>
<style lang="scss" scoped>
.tab-container {
  margin: 30px;
}
</style> -->