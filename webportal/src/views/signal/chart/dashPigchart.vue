<template>
    <div :id="id" :class="className" :style="{ height, width }"/>
</template>
<script lang="ts">
export default {
  name: 'DashPigchart',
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
    import resize from '@/utils/resize';
    import { getSignalcountInfo } from '@/api/signalinfo';
    export interface DashPigInfo {
        signalinfo: Record<string, number>,
    }
    const props = defineProps({
        id: {
            type: String,
            default: 'dashPigchart',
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
        dashInfo:{} as DashPigInfo,
    })

    const canvas = document.createElement('canvas');
    const ctx = canvas.getContext('2d')!;
    canvas.width = canvas.height = 100;
    ctx.textAlign = 'center';
    ctx.textBaseline = 'middle';
    ctx.globalAlpha = 0.08;
    ctx.font = '20px Microsoft Yahei';
    ctx.translate(50, 50);
    ctx.rotate(-Math.PI / 4);

    function initChart(data:DashPigInfo){
        const dashChart = init(document.getElementById(props.id) as HTMLDivElement);
        dashChart.setOption({
            backgroundColor: {
                type: 'pattern',
                image: canvas,
                repeat: 'repeat'
            },
            tooltip: {},
            legend: {
                right:'10%',
                data: ['Datastream_offline']
            },
            title: [
            {
                text: 'Signal Info DashBoard',
                left:"45%"
            },
        ],
        grid: [
            {
            top: 50,
            width: '50%',
            left: 10,
            containLabel: true
            },
        ],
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
                type: 'value',
                name: 'number',
                splitLine: {
                    show: false
                }
            }
        ],
        yAxis: [
    {
      type: 'category',
      data: Object.keys(data.signalinfo),
      splitLine: {
        show: true
      }
    },
  ],
  series: [
        {
            type: 'bar',
            stack: 'chart',
            // z: 3,
            label: {
                position: 'right',
                show: true
            },
            data: Object.keys(data.signalinfo).map(function (key) {
                return data.signalinfo[key];
            })
        },
        {
            type: 'pie',
            left:'50%',
            data: Object.keys(data.signalinfo).map(function (key) {
                return {
                name: key,
                value: data.signalinfo[key]
                };
            })
        },
    ]
})
} 
function getPigImgInfo(){
    getSignalcountInfo().then((data) => {
        state.dashInfo.signalinfo = data.data
        initChart(state.dashInfo)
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
            getPigImgInfo();
        });
    });
</script>

