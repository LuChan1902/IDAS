<template>
    <div :id="id" :class="className" :style="{ height, width }"/>
</template>
<script lang="ts">
export default {
  name: 'PigChart',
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
    watch,
    } from 'vue';
    import { init, number, } from 'echarts';
    import resize from '@/utils/resize';
import { getServerSummaryStorage } from '@/api/storageinfo';
    export interface StoragePigInfo {
        storageSum: object,
        storageInfo: Record<string, number>,
        storageInfolist: [],
    }
    const props = defineProps({
        id: {
            type: String,
            default: 'pigChart',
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
        pigOptions:{
            type: Number,
            require:true,
        }
    });
    watch(
        () => props.pigOptions,
        (value) => {
            if(value == null)
                value = 0
            getServerSummaryStorage(value).then((data) => {
                state.dashInfo.storageInfolist = data.data
                initChart(state.dashInfo);
            })      
        }
    );
    const state = reactive({
        dashInfo:{} as StoragePigInfo,
    })
    const { mounted, chart, beforeDestroy, activated, deactivated } = resize();
    function initChart(data:StoragePigInfo){
        const pigChart = init(document.getElementById(props.id) as HTMLDivElement);
        pigChart.setOption({
            tooltip: {
                trigger: 'item'
            },
            legend: {
                orient: 'vertical',
                right:50,
                top:'20%',
            },
            series: [
                {
                name: 'used',
                type: 'pie',
                radius: [0, '75%'],
                tooltip: {
                trigger: 'item',
                formatter: function(params:any) {
                    return params.marker + params.name + ' : ' + params.value + ' (' + params.percent + '%)';
                    }
                },
                data: data.storageInfolist,
                emphasis: {
                    itemStyle: {
                    shadowBlur: 10,
                    shadowOffsetX: 0,
                    shadowColor: 'rgba(0, 0, 0, 0.5)'
                    }
                }
                }
            ]
        })
    }
    onBeforeUnmount(() => {
        beforeDestroy();
    });

    onActivated(() => {
        activated();
    });

    onDeactivated(() => {
        deactivated();
    });
    onMounted(() => {
        mounted();
        nextTick(() => {
            // initChart();
        });
    });
</script>