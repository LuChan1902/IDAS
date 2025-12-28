<template>
    <div :id="id" :class="className" :style="{ height, width }"/>
</template>
<script lang="ts">
export default {
  name: 'DataStream',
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
    import {  getOfflinestream } from '@/api/storageinfo';
    export interface OfflineDataStream {
        timeData: string[]
        offline_datastream: string[]
    }
    const props = defineProps({
        id: {
            type: String,
            default: 'dataStream',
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
    const state = reactive({
        storageinfodata:{} as OfflineDataStream,
    })
    // data:DataStream
    function initChart(data:OfflineDataStream){
        const streamLine = init(document.getElementById(props.id) as HTMLDivElement);
        streamLine.setOption({
            tooltip: {
                trigger: 'axis',
                position: function (pt: any[]) {
                return [pt[0], '10%'];
                }
            },
            legend: {
                right:'10%',
                data: ['Datastream_offline']
            },
            title: {
                left: 'center',
                text: "Offline DataSteam Info"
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
            xAxis: [
                {
                type: 'category',
                boundaryGap: false,
                data: data.timeData
            },
            ],
            yAxis: {
                name: 'GB/s',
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
                name: 'Datastream_offline',
                type: 'line',
                // color:'green',
                // lineStyle: {
                //     color: 'red' // 设置曲线颜色为红色
                // },
                data: data.offline_datastream
                },
            ]
        })
    } 
    function getDatastreamPoint(){
        getOfflinestream().then((data)=>{
            state.storageinfodata.timeData = data.data[0]
            state.storageinfodata.offline_datastream= data.data[1]
            initChart(state.storageinfodata)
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
    getDatastreamPoint();
    // getEASTDatastreamPoint();
    // const intervalId = setInterval(() => {
    //     getDatastreamPoint();
    //     // getEASTDatastreamPoint();
    // }, 5000);
//     onBeforeUnmount(() => {
//         clearInterval(intervalId);
//   });
});
</script>