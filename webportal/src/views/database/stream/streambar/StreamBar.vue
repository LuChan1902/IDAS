<template>
    <div :id="id" :class="className" :style="{ height, width }"/>
</template>
<script lang="ts">
export default {
  name: 'StreamBar',
};
</script>
<script setup lang="ts">
    import {
    nextTick,
    onActivated,
    onBeforeUnmount,
    onDeactivated,
    onMounted,
    reactive,
    toRef,
    toRefs,
    watch,
    } from 'vue';
    import { init, EChartsOption } from 'echarts';
    import * as echarts from 'echarts';
    import { ca } from 'element-plus/es/locale';
    import resize from '@/utils/resize';
    import { getEASTBarChartInfo } from '@/api/storageinfo';
    const props = defineProps({
        id: {
            type: String,
            default: 'streamBar',
        },
        className: {
            type: String,
            default: 'chart',
        },
        width: {
            type: String,
            default: '100%',
            required: true,
        },
        height: {
            type: String,
            default: '100%',
            required: true,
            },
    });
    const { mounted, chart, beforeDestroy, activated, deactivated } = resize();
    function initChart(data:number[]){
        const streamBar = init(document.getElementById(props.id) as HTMLDivElement);
        streamBar.setOption({
            title: {
                left: 'center',
                text: "RealTime Steaming"
            },
            yAxis: {
                name: 'GB',
                // max: 'dataMax'
            },
            xAxis: {
                type: 'category',
                data: ['east', 't1', 't2', 't3', 't4','t5', 't6', 't7', 't8'],
                // inverse: true,
                // animationDuration: 300,
                // animationDurationUpdate: 300,
            },
            series: [
                {
                // realtimeSort: true,
                name: 'Datastream_east',
                type: 'bar',
                data: data,
                label: {
                    show: true,
                    position: 'top',
                    valueAnimation: true
                }
                }
            ],
            legend: {
                right:'10%',
                show: true
            },
            // animationDuration: 0,
            // animationDurationUpdate: 3000,
            // animationEasing: 'linear',
            // animationEasingUpdate: 'linear'
        })
    } 
    function getydata(){
        getEASTBarChartInfo().then((data) =>{
            initChart(data.data)
        })
    }
    onActivated(() => {
        activated();
    });

    onDeactivated(() => {
        deactivated();
    });
    onMounted(() => {
    mounted();
    getydata();
    const intervalId = setInterval(() => {
        getydata();
    }, 3000);
    onBeforeUnmount(() => {
        clearInterval(intervalId);
  });
});
</script>