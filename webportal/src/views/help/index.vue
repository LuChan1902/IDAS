<template>
    <div class="app-container">  
      help
        <!-- <el-table
        :data="statusinfo"
          highlight-current-row
          border
          fit
        >
          <el-table-column label="Discharge status" prop="disstatus" align="center"/>
          <el-table-column label="Phase 1 data collection" prop="ph1" align="center" />
          <el-table-column label="Phase 2 data collection" prop="ph2" align="center" />
        </el-table> -->
    </div>
    
</template>
<script setup lang="ts">
import { getSystemstatusinfo } from '@/api/status';
import { Systemstatusinfo } from '@/api/status/type';
import { onMounted, reactive, ref, toRefs } from 'vue';
const state = reactive({
    statusinfo: [] as Systemstatusinfo[],
});
const { statusinfo } = toRefs(state);
function getstatuslist() {
  getSystemstatusinfo().then((data) => {
    var a = {'disstatus':1,'ph1':'','ph2':''}
    state.statusinfo = [
      {disstatus:'Discharge end : ' + data.data.end, ph1:'',ph2:''},
      {disstatus:'', ph1:'Filemetadata Total: 2 ; Completed: ' + data.data.filemetadata,ph2:''},
      {disstatus:'', ph1:'Expemetadata Total: 8 ; Completed: ' + data.data.expemetadata,ph2:''},
      {disstatus:'', ph1:'Campaigndata Total: 1 ; Completed: ' + data.data.campdata,ph2:''},
      {disstatus:'', ph1:'',ph2:'Update_by_year Total: 1 ; Completed: ' + data.data.update_by_year},
      {disstatus:'', ph1:'',ph2:'Update_by_month Total: 1 ; Completed: ' + data.data.update_by_month},
      {disstatus:'', ph1:'',ph2:'Update_by_day Total: 1 ; Completed: ' + data.data.update_by_day},
      {disstatus:'', ph1:'',ph2:'Update_by_shot Total: 1 ; Completed: ' + data.data.update_by_shot},
      {disstatus:'', ph1:'',ph2:'Update_by_campaign Total: 1 ; Completed: ' + data.data.update_by_campaign},
      {disstatus:'', ph1:'',ph2:'Update_md5 Total: 18 ; Completed: ' + data.data.update_md5},
      {disstatus:'', ph1:'',ph2:'Update_mdsplustree Total: 1 ; Completed: ' + data.data.update_mdsplustree},
      {disstatus:'', ph1:'',ph2:'Update_offstream Total: 1 ; Completed: ' + data.data.update_offstream},
      {disstatus:'', ph1:'',ph2:'Update_staticsinfo Total: 1 ; Completed: ' + data.data.update_staticsinfo},
    ]
    console.log(data.data)
    // state.statusinfo = data.data
  })
}
onMounted(() => {
  getstatuslist()
});
</script>
<style lang="scss" scoped>
.demo-progress .el-progress--line {
  margin-bottom: 15px;
  max-width: 600px;
}
</style>