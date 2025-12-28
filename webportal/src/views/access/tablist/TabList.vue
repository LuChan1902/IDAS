<template>
  <el-table :data="accesslist" border fit highlight-current-row style="width: 100%">
    <el-table-column label="Statistical type" prop="label" align="center"/>
    <el-table-column label="Online User Total" prop="key" align="center"/>
  </el-table>
</template>
<script lang="ts">
export default {
  name: 'TabList',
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
    import * as echarts from 'echarts';
    import resize from '@/utils/resize';
    import { ca } from 'element-plus/es/locale';
    import { string } from 'vue-types';
    export interface AccessData {
        label: string;
        key: string;
    }
    const a = [
            { label: 'ASIPP Users ', key: '1200' },
            { label: 'External Users', key: '300' },
    ]
    const b = [
            { label: 'node1', key: '3' },
            { label: 'node2', key: '5' },
            { label: 'node3', key: '9' },
            { label: 'node4', key: '8' },
    ]
    const c = [
            { label: '204.12', key: '11' },
            { label: '10.97', key: '12' },
            { label: 'as01', key: '7' },
            { label: 'as02', key: '9' },
            { label: 'as03', key: '10' },
            { label: 'as04', key: '5' },
            { label: 'as05', key: '8' },
            { label: 'as06', key: '10' },
            { label: 'as07', key: '5' },
            { label: 'as08', key: '1' },
            { label: '204.42', key: '10' }
    ]
    const d = [
            { label: 'cs1', key: '12' },
            { label: 'cs2', key: '15' },
            { label: 'cs3', key: '12' },
            { label: 'cs4', key: '15' },
            { label: 'cs5', key: '12' },
            { label: 'cs6', key: '15' },
            { label: 'cs7', key: '12' },
            { label: 'cs8', key: '15' },
    ]
    const props = defineProps({
        id: {
            type: String,
            default: 'tabList',
        },
        access:{
            type: String,
            default: 'TU',
        }
    });
    watch(
      () => props.access,
      (newValue) => {
        getInfo(newValue);
      }
    );
    const { mounted, chart, beforeDestroy, activated, deactivated } = resize();
    const state = reactive({
        accType:{} as string | Object,
        accesslist:[] as AccessData[],
    })

    const { accesslist } = toRefs(state);

    function getInfo(query: string) {
      if (query === 'TU') state.accesslist = a;
      if (query === 'GO') state.accesslist = b;
      if (query === 'MO') state.accesslist = c;
      if (query === 'CO') state.accesslist = d;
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
        getInfo(props.access);
      });
    });
function handler(val: any) {
  throw new Error('Function not implemented.');
}
</script>