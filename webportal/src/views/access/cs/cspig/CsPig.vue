<template>
    <div :id="id" :class="className" :style="{ height, width }"/>
</template>
<script lang="ts">
export default {
  name: 'CsPig',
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
import { getCSPigInfo } from '@/api/access';
    const props = defineProps({
        id: {
            type: String,
            default: 'csPig',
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
        csAccessinfo:{} as Record<string, number>,
    })
    function initChart(data:Record<string, number>){
        const csPig = init(document.getElementById(props.id) as HTMLDivElement);
        csPig.setOption({
            title: {
                text: 'CS Online Distribution',
                left: 'center',
                top: '8%',
            },
            tooltip: {
                trigger: 'item'
            },
            legend: {
                orient: 'vertical',
                top: '8%',
                left: '20%'
            },
            series: [
            {
                name: 'Access From',
                type: 'pie',
                radius: [0, '70%'],
                center: ['50%', '60%'],
                data: Object.keys(data).map(function (key) {
                    return {
                        name: key,
                        value: data[key]
                    };
                }),
                emphasis: {
                    itemStyle: {
                    shadowBlur: 10,
                    shadowOffsetX: 0,
                    shadowColor: 'rgba(0, 0, 0, 0.5)'
                    }
                }
            }
        ]
        })
    } 
    function getPigImgInfo(){
        getCSPigInfo().then((data)=>{
            console.log(data.data)
            state.csAccessinfo = data.data
            initChart(state.csAccessinfo)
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