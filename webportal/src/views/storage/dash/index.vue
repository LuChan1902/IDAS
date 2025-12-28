<template>
    <div class="dashboard-container">  
        <div class="container">
            <div class="wide-element">
                <StackChart id="sc2" :data-options="dataOptions" height="100%" />
            </div>
            <div class="normal-element">
                <PigChart id="pc2" :pig-options="rate" height="100%" />
            </div>
        </div>
    </div>
</template>
<script setup lang="ts">
import DashpigList from './dashpiglist/DashpigList.vue'
import StackChart from '../pigchart/stackchart/StackChart.vue'
import PigChart from '../pigchart/stackchart/PigChart.vue'
import { onMounted, reactive, toRefs } from 'vue';
import { getDashboard, getServerdashList } from '@/api/storageinfo';
const state = reactive({
    dataOptions: { title:'' , xAxisData: [] as Object[], used:[] as Object[], avil:[] as Object[] },
    rate:{} as number,
});
const { dataOptions,rate } =  toRefs(state);
onMounted(() => {
    getServerdashList().then((data) => {
        state.dataOptions.xAxisData =  data.data[0];
        state.dataOptions.used =  data.data[1];
        state.dataOptions.avil =  data.data[2];
        getDashboard().then(({ data }) => {
            state.dataOptions.title = "Storage Overview (" + data.storagesum + " TB)";
        }) 
    })
    state.rate = 0;
});
</script>
<style lang="scss" scoped>
.container {
    display: flex;
    align-self: flex-start;
    height: calc(100vh - 84px);
}
.wide-element {
    flex: 2; /* 使子元素均分行的宽度 */
}

.normal-element {
    flex: 1; /* 使子元素均分行的宽度 */
}
</style>