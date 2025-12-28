<template>
    <div class="app-container"> 
      <el-descriptions  :column="3" size="large" border>
        <el-descriptions-item align="center" size="large">
          <template #label>
            <span class="top-label">Current ShotNo</span>
          </template>
          <span class="top-text">{{curshot}}</span>
        </el-descriptions-item>
        <el-descriptions-item align="center" size="large">
          <template #label>
            <span class="top-label">Valid Shot Total</span>
          </template>
          <span class="top-text">{{shotsum}}</span>
        </el-descriptions-item>
      </el-descriptions>
      <div class="chart-container">
        <ShotDetail
          id="shotDetail"
          height="100%" width="100%"
        />
      </div> 
    </div>
</template>
  
<script setup lang="ts">
import ShotDetail from './shotdetail/ShotDetail.vue';
import { onBeforeUnmount, onMounted, reactive, ref, toRefs } from 'vue';
import { getActiveShotSum, getNewPort } from '@/api/signalinfo';
const state = reactive({
  shotsum:'',
  curshot:'',
});
const { shotsum,curshot } =
toRefs(state);
/**
* 获取activate shot sum
*/
function handleQuery() {
  getActiveShotSum().then(({data})=>{
    state.shotsum = data
    getNewPort().then(({data})=>{
        state.curshot = data
      })
  })
}
onMounted(() => {
  handleQuery()
});
</script>
<style lang="scss" scoped>
.top-label{
  font-size: 20px; 
  color: dodgerblue;
  left: 30%;
}
.top-text{
  font-size: 20px; 
}
</style>