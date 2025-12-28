
<template>
<div class="app-container"> 
      <div class="chart-container">
        <zx-chart
            id="zxchart"
            :zx-info="zxinfo"
            height="90%" width="100%"
        />
      </div>  
    </div>
</template>
<script lang="ts">
export default {
  data(){
    return{
        zxinfo: { title:'' , xData: [] as Object[], yData:[] as Object[], ytitle:'' },
    }
  },
  methods:{
    initdata(){
      this.zxinfo.title = "Shot Number Info"
      getShotinfo().then((data) => {
        this.zxinfo.xData = data.data[0];
        this.zxinfo.yData = data.data[1];
      })
      this.zxinfo.ytitle = "Shot Total"
    }
  },
  mounted() {
    this.initdata();
  }
};
</script>
<script setup lang="ts">
import ZxChart from './zxchart/ZxChart.vue';
import { getShotinfo } from '@/api/camp';
</script>