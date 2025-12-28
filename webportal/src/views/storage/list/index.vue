<template>
    <div class="app-container"> 
      <div style="text-align: center;">
        <label style="display: inline-block; margin-bottom: 10px;">Storage List</label>
      </div>
        <el-table
          :data="storagelist"
            highlight-current-row
            border
            fit
          >
           <el-table-column label="Storage Type" prop="storageType" align="center" />
            <el-table-column label="Storage Name" prop="storageName" align="center"/>
            <el-table-column label="Storage Distribution" prop="storageDesc" align="center"/>
            <el-table-column label="Storage Model" prop="storageModel" align="center"/>
            <el-table-column label="Storage IP" prop="storageIp" align="center"/>
            <el-table-column label="Storage Mount" prop="storageMount" align="center"/>
            <el-table-column label="Size" align="center" class-name="warning-row" width="150px">
              <template v-slot="{row}" >
                <span class="link-type">{{ row.sizeSum }} TB</span>
              </template>
            </el-table-column>
            <el-table-column label="Used" align="center" width="120px">
              <template v-slot="{row}">
                <span class="link-type">{{ row.usedSum }} TB</span>
              </template>
            </el-table-column>
            <el-table-column label="Avail" align="center" width="120px">
              <template v-slot="{row}">
                <span class="link-type">{{ row.availSum }} TB</span>
              </template>
            </el-table-column>
            <el-table-column label="Used %" align="center" width="120px">
              <template v-slot="{row}">
                <span class="link-type">{{ row.storageRate }} %</span>
              </template>
            </el-table-column>
            <el-table-column label="AC Time" prop="ctime" align="center"/>
          </el-table>
    </div>
</template>
<script setup lang="ts">
import { onMounted, reactive, ref, toRefs } from 'vue';
import { Search, ArrowLeft,ArrowRight,Refresh} from '@element-plus/icons-vue';
import { Column, ElForm, ElMessage, ElMessageBox, TableV2FixedDir } from 'element-plus';
import { da } from 'element-plus/es/locale';
import { serverStorageInfo } from '@/api/storageinfo/type';
import { getServerStoragelist } from '@/api/storageinfo';
const state = reactive({
    storagelist:[] as serverStorageInfo[]
});
const { storagelist } = toRefs(state);
const tableRowClassName = ({
  row,
  rowIndex,
}: {
  row: serverStorageInfo
  rowIndex: number
}) => {
  if (rowIndex === 7) {
    return 'warning-row'
  } else if (rowIndex === 8) {
    return 'success-row'
  }
  return ''
}
/**
* 获取server storage info list
*/
function handleQuery() {
    getServerStoragelist().then((data) => {
    state.storagelist= data.data
  })
}
onMounted(() => {
  handleQuery()
});
</script>
<style lang="scss" scoped>
.warning-row {
    background: aquamarine;
//   --el-table-tr-bg-color: var(--el-color-warning-light-9);
}
.el-table .success-row {
  --el-table-tr-bg-color: var(--el-color-success-light-9);
}
</style>