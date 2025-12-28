<template>
  <div class="dashboard-container">
    <el-descriptions  :column="3" size="large" border>
        <el-descriptions-item align="center" size="large">
          <template #label>
            <span class="top-label">Current ShotNo</span>
          </template>
          <span class="top-text">{{shotno}}</span>
        </el-descriptions-item>
    </el-descriptions>
    <div class="chart-container">
      <!-- <StreamLine
          id="streamLine"
          height="90%" width="100%"
      /> -->
      <StreamBar
          id="streamBar"
          height="90%" width="100%"
      />
  </div> 
</div>     
</template>
<script setup lang="ts">
// 组件引用
import StreamBar from './streambar/StreamBar.vue';

import { onBeforeUnmount, onMounted, reactive, ref, toRefs } from 'vue';
import { getNewPort } from '@/api/signalinfo';
const state = reactive({
  shotno:'',
});
const { shotno } =
toRefs(state);
/**
* 获取cur shotno
*/
function handleQuery() {
  getNewPort().then(({data})=>{
        state.shotno = data
      })
}
onMounted(() => {
  handleQuery()
  const intervalId = setInterval(() => {
     handleQuery();
  }, 3000);
  onBeforeUnmount(() => {
        clearInterval(intervalId);
  });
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