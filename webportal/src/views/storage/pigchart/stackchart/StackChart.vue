<template>
    <div :id="id" :class="className" :style="{ height, width }"/>
</template>
<script lang="ts">
export default {
  name: 'StackChart',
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
    const props = defineProps({
        id: {
            type: String,
            default: 'stackChart',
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
        dataOptions:{
            type:Object,
            require:true,
            default: '',
        }
    });
    watch(
        () => props.dataOptions.title,
        (value) => {
            state.title = value
            initChart();
        }
    );
    watch(
        () => props.dataOptions.xAxisData,
        (value) => {
            if(value == null || value == "")
                value = []
            state.xAxisData = value
            initChart();
        }
    );
    watch(
        () => props.dataOptions.used,
        (value) => {
            if(value == null || value == "")
                value = []
            state.used = value
            initChart();
        }
    );
    watch(
        () => props.dataOptions.avil,
        (value) => {
            if(value == null || value == "")
                value = []
            state.avil = value
            initChart();
        }
    );
    const state = reactive({
        title:'',
        xAxisData: [] as string[],
        used: [] as number[],
        avil: [] as number[],
    })
    const { mounted, chart, beforeDestroy, activated, deactivated } = resize();

    var emphasisStyle = {
    itemStyle: {
        shadowBlur: 10,
        shadowColor: 'rgba(0,0,0,0.3)'
    }
    };
    function initChart(){
        const stackChart = init(document.getElementById(props.id) as HTMLDivElement);
        stackChart.setOption({
            grid: {
                left: '3%',     // 设置左边距
                // right: '10%',    // 设置右边距
                // top: '10%',      // 设置上边距
                bottom: '5%',   // 设置下边距
                containLabel: true
            },
            legend: {
                data: ['used', 'avail'],
                left: '15%',
                top:10
            },
            title: {
                text: state.title,
                left: '70%',
            },
            // brush: {
            //     toolbox: ['rect', 'polygon', 'lineX', 'lineY', 'keep', 'clear'],
            //     xAxisIndex: 0
            // },
            toolbox: {
                feature: {
                magicType: {
                    type: ['stack']
                },
                dataView: {}
                }
            },
            tooltip: {},
            xAxis: {
                data: state.xAxisData,
                name: 'storage name',
                axisLine: { onZero: true },
                splitLine: { show: false },
                splitArea: { show: false }
            },
            yAxis: {
                name:"TB"
            },
            series: [
                {
                name: 'used',
                type: 'bar',
                stack: 'one',
                emphasis: emphasisStyle,
                data: state.used,
                barWidth:60,
                },
                {
                name: 'avail',
                type: 'bar',
                stack: 'one',
                emphasis: emphasisStyle,
                data: state.avil,
                barWidth:60,
                },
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
            initChart();
        });
    });

function handler(val: any) {
  throw new Error('Function not implemented.');
}
</script>