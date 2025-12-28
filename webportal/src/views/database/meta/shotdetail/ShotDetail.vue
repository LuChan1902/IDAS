<template>
    <div :id="id" :class="className" :style="{ height, width }" />
</template>
<script lang="ts">
export default {
  name: 'ShotDetail',
};
</script>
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
    import { da, pa } from 'element-plus/es/locale';
    import { getCoord } from '@/api/signalinfo';
    const props = defineProps({
        id: {
            type: String,
            default: 'shotDetail',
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
        top: {
            type: String,
            default: '20px',
            required: true,
        },
    });
    const formatUtil = echarts.format;
    const { mounted, chart, beforeDestroy, activated, deactivated } = resize();
    let xData: number[] = [];
    let yData: number[] = [];
    function generateData() {
        for (let j = 0; j < 400; j++) {
            xData.push(j);
        }
        for (let j = 0; j < 325; j++) {
            yData.push(j);
        }
    }
// 格式转换函数，将 List<String> 转换为 number[][] 格式
    function formatData(data: any[]) {
        return data.map((item) => {
            const cleanStr = item.replace(/,$/, ''); // 去除末尾逗号
            return JSON.parse(cleanStr);
        });
    }
    function initChart(data:any) {
        const shotDetail = init(document.getElementById(props.id) as HTMLDivElement);
        shotDetail.setOption({
            title: {
                text: 'MetaData Map',
                left: 'center'
            },  
        tooltip: {
            formatter: (params:any) => {
                const x = params.data[0];
                const y = params.data[1];
                const sum = x + 400 * y;  // 计算横纵坐标之和
                // const link = `https://example.com/?x=${x}&y=${y}`;  // 设置跳转链接
                // return `<a href="https://vuepress.vuejs.org/zh/" target="_blank">${sum}</a>`;  // 使用链接文本
                return `${sum}`;  // 显示横纵坐标之和的数值
            }
        },
        xAxis: {
            type: 'category',
            data: xData
        },
        yAxis: {
            type: 'category',
            data: yData
        },
        visualMap: {
            min: 0,
            max: 1,
            calculable: true,
            realtime: false,
            inRange: {
            color: [
                '#a50026',
                '#e8b2b2',
                '#d3d3d3',
            ]
            }
        },
        series: [
            {
                type: 'heatmap',
                data: data,
                emphasis: {
                    itemStyle: {
                    borderColor: '#333',
                    borderWidth: 1
                    }
                },
                progressive: 1000,
                animation: true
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
        generateData()
        getCoord().then(({data})=>{
            data = data
            var formattedData = formatData(data); // 将数据格式转换为 number[][]
            initChart(formattedData)
        });
       
    });
});
</script>