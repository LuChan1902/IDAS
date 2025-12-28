<template>
    <div :id="id" :class="className" :style="{ height, width }"/>
</template>
<script lang="ts">
export default {
  name: 'DashChart',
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
    import { ca, da } from 'element-plus/es/locale';
    import resize from '@/utils/resize';
    import { getDashboard, getMDSPigInfo, getSelfDAQPigInfo } from '@/api/storageinfo';
    export interface DashPigInfo {
        selfdaqInfo: Record<string, number>,
        mdsInfo: Record<string, number>,
        mdsdatasum:String,
        selfdaqsum:String,
    }
    const props = defineProps({
        id: {
            type: String,
            default: 'dashChart',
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
                text: 'MDSPlus data summary (' + data.mdsdatasum +' TB)',
                top:"2%",
                left: '50%',
                textAlign: 'center'
            },
            {
                text: 'SelfDAQ data summary ('+ data.selfdaqsum +' TB)',
                left: '50%',
                top: '50%',
                textAlign: 'center'
            },
        ],
        grid: [
            {
            top: 50,
            width: '50%',
            bottom: '59%',
            left: 10,
            containLabel: true
            },
            {
            top: '55%',
            width: '50%',
            bottom: 0,
            left: 10,
            containLabel: true
            }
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
                name: 'TB',
                splitLine: {
                    show: false
                }
            },
            {
                type: 'value',
                name: 'TB',
                gridIndex: 1,
                splitLine: {
                    show: false
                }
            }
        ],
        yAxis: [
    {
      type: 'category',
      data: Object.keys(data.mdsInfo),
      axisLabel: {
        interval: 0,
        rotate: 30
      },
      splitLine: {
        show: true
      }
    },
    {
      gridIndex: 1,
      type: 'category',
      data: Object.keys(data.selfdaqInfo),
      axisLabel: {
        interval: 0,
        rotate: 30
      },
      splitLine: {
        show: true
      }
    }
  ],
  series: [
        {
            type: 'bar',
            stack: 'chart',
            z: 3,
            label: {
                position: 'right',
                show: true
            },
            data: Object.keys(data.mdsInfo).map(function (key) {
                return data.mdsInfo[key];
            })
        },
        {
            type: 'bar',
            stack: 'component',
            xAxisIndex: 1,
            yAxisIndex: 1,
            z: 3,
            label: {
                position: 'right',
                show: true
            },
            data: Object.keys(data.selfdaqInfo).map(function (key) {
                return data.selfdaqInfo[key];
            })
        },
        {
            type: 'pie',
            radius: [0, '30%'],
            center: ['75%', '25%'],
            data: Object.keys(data.mdsInfo).map(function (key) {
                return {
                name: key,
                value: data.mdsInfo[key]
                };
            })
        },
        {
            type: 'pie',
            radius: [0, '30%'],
            center: ['75%', '75%'],
            data: Object.keys(data.selfdaqInfo).map(function (key) {
                return {
                name: key,
                value: data.selfdaqInfo[key]
                };
            })
        }
    ]
})
} 
function getPigImgInfo(){
    getSelfDAQPigInfo().then((data)=>{
            state.dashInfo.selfdaqInfo = data.data
            getMDSPigInfo().then((data) => {
                state.dashInfo.mdsInfo = data.data
                getDashboard().then(({ data }) => {
                        state.dashInfo.mdsdatasum = data.mds;
                        state.dashInfo.selfdaqsum = data.self;
                        initChart(state.dashInfo)
                    }   
                )
            })  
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

function getSelfDAQPigInfo() {
  throw new Error('Function not implemented.');
}
