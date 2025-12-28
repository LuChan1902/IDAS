<template>
    <div :id="id" :class="className" :style="{ height, width }"/>
</template>
<script lang="ts">
export default {
  name: 'LineChart',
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
import { OtherSysQueryInfo, StorageQueryInfo } from '@/api/storageinfo/type';
import { getSelfDAQPointInfo, getStoragePoint } from '@/api/storageinfo';
    export interface CountByDayData {
        timeData: string[]
        storageinfo: string[]
        title:string
        queryId:string
    }
    const props = defineProps({
        id: {
            type: String,
            default: 'lineChart',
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
            getOtherSysPoint(state.querydata);
        }
    );
    watch(
        () => props.searchOptions.treeId,
        (value) => {
            if(value == null || value == "")
                value = 0
            state.querydata.treeId = value
            getOtherSysPoint(state.querydata);
        }
    );
    watch(
        () => props.searchOptions.subtreeId,
        (value) => {
            if(value == null || value == "")
                value = 0
            state.querydata.subtreeId = value
            getOtherSysPoint(state.querydata);
        }
    );
    const { mounted, chart, beforeDestroy, activated, deactivated } = resize();
    const state = reactive({
        storageinfodata:{} as CountByDayData,
        querydata:{} as OtherSysQueryInfo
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
                name: 'TB',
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
    function getOtherSysPoint(query:OtherSysQueryInfo){
        getSelfDAQPointInfo(query).then((data)=>{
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
            state.querydata.treeId = 1;
            // state.querydata.subtreeId = 1;
            getOtherSysPoint(state.querydata);
        });
    });

function handler(val: any) {
  throw new Error('Function not implemented.');
}
</script>