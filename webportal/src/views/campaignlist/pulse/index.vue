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
    import { getcampPulse} from '@/api/camp';

    export default {
      data(){
        return{
            zxinfo: { title:'' , xData: [] as Object[], yData:[] as Object[], ytitle:'' },
        }
      },
      methods:{
        initdata(){
          this.zxinfo.title = "Shot Pulse Info"
          getcampPulse().then((data) => {
            this.zxinfo.xData = data.data[0];
            this.zxinfo.yData = data.data[1];
          })
          this.zxinfo.ytitle = "Pulse(s)"
        }
      },
      mounted() {
        this.initdata();
      }
    };
    </script>
    <script setup lang="ts">
    import ZxChart from '../shotinfo/zxchart/ZxChart.vue';
    </script>