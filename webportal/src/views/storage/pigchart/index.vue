<template>
    <div class="dashboard-container"> 
        <div class="container">
            <div class="wide-element">
                <StackChart id="sc1" :data-options="dataOptions1" height="220%" />
            </div>
            <div class="normal-element">
                <PigChart id="pc1" :pig-options="rate1"/>
            </div>
        </div>
        <div class="container">
            <div class="wide-element">
                <StackChart id="sc2" :data-options="dataOptions2" height="220%" />
            </div>
            <div class="normal-element">
                <PigChart id="pc2" :pig-options="rate2"/>
            </div>
        </div>
        <div class="container">
            <div class="wide-element">
                <StackChart id="sc3" :data-options="dataOptions3" height="220%" />
            </div>
            <div class="normal-element">
                <PigChart id="pc3" :pig-options="rate3"/>
            </div>
        </div>
        <div class="container">
            <div class="wide-element">
                <StackChart id="sc4" :data-options="dataOptions4" height="220%" />
            </div>
            <div class="normal-element">
                <PigChart id="pc4" :pig-options="rate4"/>
            </div>
        </div>
    </div>
</template>
<script lang="ts">
export default {
  data(){
    return{
        dataOptions1: { title:'' , xAxisData: [] as Object[], used:[] as Object[], avil:[] as Object[] },
        dataOptions2: { title:'' ,xAxisData: [] as Object[], used:[] as Object[], avil:[] as Object[] },
        dataOptions3: { title:'' ,xAxisData: [] as Object[], used:[] as Object[], avil:[] as Object[]},
        dataOptions4: { title:'' ,xAxisData: [] as Object[], used:[] as Object[], avil:[] as Object[] },
        rate1: {} as number,
        rate2: {} as number,
        rate3: {} as number,
        rate4: {} as number,
    }
  },
  methods:{
    initdata(){
        getServerStorageList(1).then((data) => {
            this.dataOptions1.title = "mdsdaqnew";
            this.dataOptions1.xAxisData = data.data[0];
            this.dataOptions1.used =  data.data[1];
            this.dataOptions1.avil =  data.data[2];
      })
      getServerStorageList(2).then((data) => {
            this.dataOptions2.title = "mdsdaqarch";
            this.dataOptions2.xAxisData = data.data[0];
            this.dataOptions2.used =  data.data[1];
            this.dataOptions2.avil =  data.data[2];
      })
      getServerStorageList(3).then((data) => {
            this.dataOptions3.title = "selfdaq";
            this.dataOptions3.xAxisData = data.data[0];
            this.dataOptions3.used =  data.data[1];
            this.dataOptions3.avil =  data.data[2];
      })
      getServerStorageList(4).then((data) => {
            this.dataOptions4.title = "analysis";
            this.dataOptions4.xAxisData = data.data[0];
            this.dataOptions4.used =  data.data[1];
            this.dataOptions4.avil =  data.data[2];
      })
      this.rate1  = 1
      this.rate2  = 2
      this.rate3  = 3
      this.rate4  = 4
    }
  },
  mounted() {
    this.initdata();
  }
};
</script>
<script setup lang="ts">
import StackChart from './stackchart/StackChart.vue'
import PigChart from './stackchart/PigChart.vue'
import { getServerStorageList, getServerStorageRateList } from '@/api/storageinfo';
import { any } from 'vue-types';
import { number } from 'echarts';
</script>
<style lang="scss" scoped>
.container {
  display: flex;  /* 使用Flex布局容器 */
}
.wide-element {
  flex: 2; /* 设置为较宽的元素，占用可用空间的2倍 */
}

.normal-element {
    flex: 1; /* 普通元素，占用可用空间的1倍 */
}
</style>