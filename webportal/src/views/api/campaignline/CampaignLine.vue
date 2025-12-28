<template>
    <div :id="id" :class="className" :style="{ height, width }" />
</template>
<script lang="ts">
export default {
    name: 'CampaignLine',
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
    } from 'vue';
    import { init, EChartsOption } from 'echarts';
    import * as echarts from 'echarts';
    import resize from '@/utils/resize';
    import { da, pa } from 'element-plus/es/locale';
    import { getTimeLine } from '@/api/camp';
    const props = defineProps({
        id: {
            type: String,
            default: 'campaignLine',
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
    // '2024-2029'
    var categories = ['2006~2011','2012~2017','2018~2023',];
    const state = reactive({
        timeLine : [] as Object[]
    })
    
    function renderItem(params: any, api: any) {
        var categoryIndex = api.value(0);
        var start = api.coord([api.value(1), categoryIndex]);
        var end = api.coord([api.value(2), categoryIndex]);
        var height = api.size([0, 1])[1] * 0.6;
        var rectShape = echarts.graphic.clipRectByRect(
            {
                x: start[0],
                y: start[1] - height / 2,
                width: end[0] - start[0],
                height: height
            },
            {
                x: params.coordSys.x,
                y: params.coordSys.y,
                width: params.coordSys.width,
                height: params.coordSys.height
            }
        );
        return (
            rectShape && {
            type: 'rect',
            transition: ['shape'],
            shape: rectShape,
            style: api.style()
            }
        );
    }
    function initChart(data:any) {
        const campaignLine = init(document.getElementById(props.id) as HTMLDivElement);
        campaignLine.setOption({
            title: {
                text: 'Campaign TimeLine',
                left: 'center'
            },  
            tooltip: {
                formatter: function (params: any) {
                    return params.marker + '&nbspCamId: ' + params.value[3] +  
                    '<br/>&nbsp&nbsp&nbsp&nbspStart Time: ' + params.value[4] +
                    '<br/>&nbsp&nbsp&nbsp&nbspEnd Time: ' + params.value[5]
                }
            },
            dataZoom: [
                {
                    type: 'slider',
                    filterMode: 'weakFilter',
                    showDataShadow: false,
                    top: 400,
                    labelFormatter: ''
                },
                {
                    type: 'inside',
                    filterMode: 'weakFilter'
                }
            ],
            grid: {
                height: 300
            },
            xAxis: {
                type: 'value',
                // interval: 300,
                // max:2100
            },
            yAxis: {
                data: categories
            },
            series: [
            {
                type: 'custom',
                renderItem: renderItem,
                encode: {
                    x: [1, 2],
                    y: 0
                },
                data: data
                }
            ]
    })
    }
    function getTimeLineNumber(){
        getTimeLine().then((data) => {
            // {"value": [0,10,20,1,'2006-02','2007-05'],"itemStyle": {"normal": {"color":  '#7b9ce1'}}},
            var lenth = data.data.length
            for(var i = 0; i < lenth; i++){
                state.timeLine.push({
                    value: data.data[i],
                    itemStyle: {"normal": {"color":  '#7b9ce1'}}
                })
            }
            console.log(state.timeLine)
            initChart(state.timeLine)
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
        getTimeLineNumber()
    });
});
</script>
