<template>
    <div :id="id" :class="className" :style="{ height, width }"/>
</template>
<script lang="ts">
export default {
  name: 'ShotCount',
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
    import resize from '@/utils/resize';
    import { ca } from 'element-plus/es/locale';
import { StorageQueryInfo } from '@/api/storageinfo/type';
import { getStoragePoint } from '@/api/storageinfo';
    export interface CountByDayData {
        timeData: string[]
        storageinfo: string[]
        title:string
        queryId:string
    }
    const props = defineProps({
        id: {
            type: String,
            default: 'shotCount',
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
        searchOptions:{
            type:Object,
            require:true,
            default: '',
        }
    });
    watch(
        () => props.searchOptions.funId,
        (value) => {
            if(value == null || value == "")
                value = 1
            state.querydata.funId = value
            getFilePoint(state.querydata);
        }
    );
    watch(
        () => props.searchOptions.subId,
        (value) => {
            if(value == null || value == "")
                value = 0
            state.querydata.subId = value
            getFilePoint(state.querydata);
        }
    );

    const { mounted, chart, beforeDestroy, activated, deactivated } = resize();
    const state = reactive({
        storageinfodata:{} as CountByDayData,
        querydata:{} as StorageQueryInfo
    })
    function initChart(data:CountByDayData){
        const countShot = init(document.getElementById(props.id) as HTMLDivElement);
        countShot.setOption({
            tooltip: {
                trigger: 'axis',
                position: function (pt: any[]) {
                return [pt[0], '10%'];
                }
            },
            toolbox: {
                feature: {
                dataZoom: {
                    yAxisIndex: 'none'
                },
                restore: {},
                saveAsImage: {}
                }
            },
            xAxis: {
                type: 'category',
                boundaryGap: false,
                data: data.timeData
            },
            yAxis: {
                name: 'GB',
                type: 'value',
                boundaryGap: [0, 0]
            },
            dataZoom: [
                {
                type: 'inside',
                start: 0,
                end: 100
                },
                {
                start: 0,
                end: 100
                }
            ],
            series: [
                {
                name: 'storageinfo',
                type: 'line',
                // smooth: true,
                // symbol: 'none',
                // areaStyle: {},
                data: data.storageinfo
                }
            ]
        })
    } 
    function getFilePoint(query:StorageQueryInfo){
        getStoragePoint(query).then((data)=>{
            state.storageinfodata.timeData = data.data[0]
            state.storageinfodata.storageinfo = data.data[1]
            initChart(state.storageinfodata)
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
            state.querydata.funId = 1;
            state.querydata.subId = 0;
            getFilePoint(state.querydata);
        });
    });

function handler(val: any) {
  throw new Error('Function not implemented.');
}
</script>