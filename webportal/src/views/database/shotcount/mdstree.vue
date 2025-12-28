<template>
    <div class="app-container"> 
      <div style="text-align: center;">
        <label style="display: inline-block; margin-bottom: 10px;">MDSPlus Tree Info List</label>
      </div>
        <el-table
          :data="mdstreelist"
            highlight-current-row
            border
            fit
          >
          <el-table-column label="Tree Id" prop="tree_id" align="center" width="100"/>
            <el-table-column label="Tree Name" prop="tree_name" align="center"/>
            <el-table-column label="Tree Size" align="center">
              <template v-slot="{row}">
                <span class="link-type">{{ row.tree_size }} TB</span>
              </template>
            </el-table-column>
            <el-table-column label="Tree Description" prop="tree_desc" align="center"/>
            <el-table-column label="Ac Time" prop="ctime" align="center"  />
          </el-table>
    </div>
</template>
<script setup lang="ts">
import { onMounted, reactive, ref, toRefs } from 'vue';
import { Search, ArrowLeft,ArrowRight,Refresh} from '@element-plus/icons-vue';
import { Column, ElForm, ElMessage, ElMessageBox, TableV2FixedDir } from 'element-plus';
import { da } from 'element-plus/es/locale';
import { mdsTreelist, OtherStorageInfo, SelfDaqSearchInfo } from '@/api/storageinfo/type';
import { getMdsTreelist, getSelfInfo } from '@/api/storageinfo';
const state = reactive({
  mdstreelist:[] as mdsTreelist[]
});
const { mdstreelist } = toRefs(state);
/**
* 获取selfDaq
*/
function handleQuery() {
  getMdsTreelist().then((data) => {
    console.log(data)
    state.mdstreelist = data.data
  })
}
onMounted(() => {
  handleQuery()
});
</script>