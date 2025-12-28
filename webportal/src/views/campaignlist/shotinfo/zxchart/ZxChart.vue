<template>
    <div :id="id" :class="className" :style="{ height, width }"/>
</template>
<script lang="ts">
export default {
  name: 'ZxChart',
};
</script>
<script setup lang="ts">
    import { onActivated,onDeactivated,onMounted,reactive, watch} from 'vue';
    import { init } from 'echarts';
    import resize from '@/utils/resize';
import { getShotinfo } from '@/api/camp';
    export interface Shotinfo {
        timeData: string[]
        shotsum: string[]
    }
    const props = defineProps({
        id: {
            type: String,
            default: 'zxChart',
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
        zxInfo: {
            type: Object,
            required: true,
        },
    });
    watch(
        () => props.zxInfo.title,
        (value) => {
            state.title = value
            initChart()
        }
    );
    watch(
        () => props.zxInfo.xData,
        (value) => {
            state.timeData = value
            initChart()
        }
    );
    watch(
        () => props.zxInfo.yData,
        (value) => {
            state.shotsum = value
            initChart()
        }
    );
    watch(
        () => props.zxInfo.ytitle,
        (value) => {
            state.ytitle = value;
            initChart()
        }
    );
    const { mounted, chart, beforeDestroy, activated, deactivated } = resize();
    const state = reactive({
        shotinfodata:{} as Shotinfo,
        title:String,
        ytitle:String,
        timeData: [] as string[],
        shotsum: [] as string[],
    })
    function initChart(){
        const zxChart = init(document.getElementById(props.id) as HTMLDivElement);
        zxChart.setOption({
            tooltip: {
                trigger: 'axis',
                position: function (pt: any[]) {
                return [pt[0], '10%'];
                }
            },
            legend: {
                right:'10%',
                data: ['shot number']
            },
            title: {
                left: 'center',
                text: state.title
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
                data: state.timeData
            },
            ],
            yAxis: {
                name: state.ytitle,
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
                name: state.ytitle,
                type: 'line',
                data: state.shotsum
                },
            ]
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
    });
</script>