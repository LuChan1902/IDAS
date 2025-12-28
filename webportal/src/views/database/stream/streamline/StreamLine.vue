<template>
    <div :id="id" :class="className" :style="{ height, width }"/>
</template>
<script lang="ts">
export default {
  name: 'StreamLine',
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
import { getDatastream, getEASTstream } from '@/api/storageinfo';
    export interface DataStream {
        timeData: string[]
        ds_sum: string[]
        ds_east:string[]
        ds_east1:string[]
    }
    const props = defineProps({
        id: {
            type: String,
            default: 'streamLine',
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
        storageinfodata:{} as DataStream,
    })
    // data:DataStream
    function initChart(data:DataStream){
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
                data: ['Datastream_sum','Datastream_east','Datastream_east1' ]
            },
            title: {
                left: 'center',
                text: "RealTime DataSteam Info"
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
                name: 'MB',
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
                name: 'Datastream_sum',
                type: 'line',
                data: data.ds_sum
                },
                {
                name: 'Datastream_east',
                type: 'line',
                data:  data.ds_east
                },
                {
                name: 'Datastream_east1',
                type: 'line',
                data: data.ds_east1
                },
            ]
        })
    } 
    function getDatastreamPoint(){
        getDatastream().then((data)=>{
            state.storageinfodata.timeData = data.data[0]
            state.storageinfodata.ds_sum = data.data[1]
            state.storageinfodata.ds_east = data.data[2]
            state.storageinfodata.ds_east1 = data.data[3]
            initChart(state.storageinfodata)
        })
    }
    //     function getEASTDatastreamPoint(){
    //         getEASTstream().then((data)=>{
    //         state.storageinfodata.timeData = data.data[0]
    //         state.storageinfodata.ds_sum = data.data[1]
    //         initChart(state.storageinfodata)
    //     })
    // }
    // onBeforeUnmount(() => {
    //     beforeDestroy();
    // });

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
    const intervalId = setInterval(() => {
        getDatastreamPoint();
        // getEASTDatastreamPoint();
    }, 5000);
    onBeforeUnmount(() => {
        clearInterval(intervalId);
  });
});
</script>