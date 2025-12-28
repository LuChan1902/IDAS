<template>
    <div :id="id" :class="className" :style="{ height, width }"/>
</template>
<script lang="ts">
export default {
  name: 'UserPig',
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
import { getExternalInfo, getInternalInfo } from '@/api/access';
    export interface UserPigInfo {
        internal: Record<string, number>,
        external: Record<string, number>,
    }
    const props = defineProps({
        id: {
            type: String,
            default: 'userPig',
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
        userAccessinfo:{} as UserPigInfo,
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

    function initChart(data:UserPigInfo){
        const userPig = init(document.getElementById(props.id) as HTMLDivElement);
        userPig.setOption({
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
                text: 'ASIPP Users Details',
                left: '25%',
                top: '10%',
                textAlign: 'center'
                },
                {
                text: 'External Users Details',
                left: '75%',
                top: '10%',
                textAlign: 'center'
                }
            ],
            series: [
                    {
                        type: 'pie',
                        radius: [0, '50%'],
                        center: ['25%', '50%'],
                        data: Object.keys(data.internal).map(function (key) {
                            return {
                            name: key,
                            value: data.internal[key]
                            };
                        })
                    },
                    {
                        type: 'pie',
                        radius: [0, '50%'],
                        center: ['75%', '50%'],
                        data: Object.keys(data.external).map(function (key) {
                            return {
                            name: key,
                            value: data.external[key]
                            };
                        })
                    }
                ]
})
    } 
    function getPigImgInfo(){
        getInternalInfo().then((data)=>{
            state.userAccessinfo.internal = data.data
            getExternalInfo().then((data) => {
                state.userAccessinfo.external = data.data
                initChart(state.userAccessinfo)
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

function getInternalInfo() {
  throw new Error('Function not implemented.');
}

function getInternalInfo() {
  throw new Error('Function not implemented.');
}
