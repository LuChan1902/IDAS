<!-- status 柱状图 -->
<template>
    <div :id="id" :class="className" :style="{ height, width }"/>
</template>
<script lang="ts">
export default {
  name: 'StatusLine',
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
    import { getEASTBarChartInfo } from '@/api/storageinfo';
import { getSystemstatusinfo } from '@/api/status';
    const props = defineProps({
        id: {
            type: String,
            default: 'statusLine',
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
    function initChart(data:number[]){
        const streamBar = init(document.getElementById(props.id) as HTMLDivElement);
        streamBar.setOption({
            title: {
                left: 'center',
                text: "System Status"
            },
            yAxis: {
                name: 'number',
            },
            xAxis: {
                type: 'category',
                data: ['End','Filemeta', 'Expemeta', 'Campaign', 'Year','Month', 'Day',
                 'Shot', 'Campaign','Md5','Mdstree','Offstream','Statics'],
            },
            series: [
                {
                name: 'System status',
                type: 'bar',
                data: data,
                label: {
                    show: true,
                    position: 'top',
                    valueAnimation: true
                }
                }
            ],
            legend: {
                right:'10%',
                show: true
            },
        })
    } 
    function getydata(){
        getSystemstatusinfo().then((data) =>{
            var a = [data.data.end,data.data.filemetadata,data.data.expemetadata,data.data.campdata,
            data.data.update_by_year,data.data.update_by_month,data.data.update_by_day,data.data.update_by_shot,data.data.update_by_campaign,
            data.data.update_md5,data.data.update_mdsplustree,data.data.update_offstream,data.data.update_staticsinfo
            ]
            initChart(a)
        })
    }
    onActivated(() => {
        activated();
    });

    onDeactivated(() => {
        deactivated();
    });
    onMounted(() => {
    getydata();
    const intervalId = setInterval(() => {
        getydata();
    }, 5000);
    onBeforeUnmount(() => {
        clearInterval(intervalId);
  });
});
</script>