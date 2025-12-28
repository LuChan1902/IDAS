<template>
    <div :id="id" :class="className" :style="{ height, width }" />
</template>
  
<script setup lang="ts">
    import {
    nextTick,
    onActivated,
    onBeforeUnmount,
    onDeactivated,
    onMounted,
    } from 'vue';
    import { init, EChartsOption } from 'echarts';
    import * as echarts from 'echarts';
    import resize from '@/utils/resize';
    export interface ILineChartData {
        expectedData: number[]
        actualData: number[]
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
    });
    const chartData = {
            expectedData: [100, 120, 161, 134, 105, 160, 165],
            actualData: [120, 82, 91, 154, 162, 140, 145]
        } 
    const { mounted, chart, beforeDestroy, activated, deactivated } = resize();
    function initChart() {
        const lineChart = init(document.getElementById(props.id) as HTMLDivElement);
        lineChart.setOption({
        xAxis: {
          data: ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'],
          boundaryGap: false,
          axisTick: {
            show: false
          }
        },
        grid: {
          left: 10,
          right: 10,
          bottom: 20,
          top: 30,
          containLabel: true
        },
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'cross'
          },
          padding: 8
        },
        yAxis: {
          axisTick: {
            show: false
          }
        },
        legend: {
          data: ['expected', 'actual']
        },
        series: [{
          name: 'expected',
          itemStyle: {
            color: '#FF005A',
            lineStyle: {
              color: '#FF005A',
              width: 2
            }
          },
          smooth: true,
          type: 'line',
          data: chartData.expectedData,
          animationDuration: 2800,
          animationEasing: 'cubicInOut'
        },
        {
          name: 'actual',
          smooth: true,
          type: 'line',
          itemStyle: {
            color: '#3888fa',
            lineStyle: {
              color: '#3888fa',
              width: 2
            },
            areaStyle: {
              color: '#f3f8ff'
            }
          },
          data: chartData.actualData,
          animationDuration: 2800,
          animationEasing: 'quadraticOut'
        }]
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
</script>