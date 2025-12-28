<script lang="ts">
export default {
  components: { CampTimeLine }, 
  name: 'Dashboard',
  data(){
    return{
      dateTime:'',
      // signalinfo微服务
      shotNum:'',
      // Experiencement接口获得[mds存储、selfdaq存储、有效炮号、轮次信息、信号总记录数]
      filesize:'',
      selfdaqfs:'',
      campaign:'',
      camstatus:'',
      activateShotNum:'',
      signalinfoTotal:'',
      // user相关
      gateAcc:'',
      mdsAcc:'',
      udaAcc:'',
      userSum:'',
      storagesum:'',
      storageused:'',
      storageavail:'',
      storagerate:'',
      intervalId1:undefined as number | undefined,
      intervalId2:undefined as number | undefined,
    }
  },

  methods: {
    getNewShotNumber(){
      getNewPort().then(({data})=>{
        this.shotNum = data
      })
    },
    getFileSizeSumInfo(){
      getDashboard().then(({ data }) => {
        this.campaign = data.camId;
        this.camstatus = data.staName;
        this.filesize = data.mds+'  TB';
        this.selfdaqfs = data.self+' TB';
        this.activateShotNum = data.ac;
        this.signalinfoTotal =  Number(data.sig).toLocaleString();
        this.udaAcc = data.udaonline;
        this.gateAcc = data.gateonline;
        this.mdsAcc = data.mdsonline;
        this.userSum = data.usersum;
        this.storagesum = data.storagesum +'  TB';
        this.storageused = data.storageused+'  TB';
        this.storageavail = data.storageavail+'  TB';
        this.storagerate = data.storagerate+'  %';
      })
    },
    getdatetime(){
        const Da = new Date();
        const yy = Da.getFullYear();
        const mm = Da.getMonth() + 1;
        const dd = Da.getDate();
        const hh = Da.getHours();
        const mf = Da.getMinutes()< 10 ? "0" +Da.getMinutes() : Da.getMinutes();
        const ss = Da.getSeconds()< 10 ? "0" +Da.getSeconds() : Da.getSeconds();
        const nowDa = yy+'-'+mm+'-'+dd+' '+hh+':'+mf+':'+ss
        this.dateTime = nowDa
     },
  },

  mounted() {
      this.getFileSizeSumInfo()
      this.getNewShotNumber()
      this.getdatetime();// 默认显示为当天时间
      this.intervalId1 = setInterval(this.getdatetime, 1000) as number;
      this.intervalId2 = setInterval(() => {
      // 定时器回调函数
      this.getNewShotNumber();
      this.getFileSizeSumInfo();
    }, 5000);
    onBeforeUnmount(() => {
        clearInterval(this.intervalId1);
        clearInterval(this.intervalId2);
  });
  },
}
</script>
<script setup lang="ts">
// 组件引用
import GithubCorner from '@/components/GithubCorner/index.vue';
import { stringifyQuery } from 'vue-router'
import SvgIcon from '@/components/SvgIcon/index.vue';
import { onBeforeUnmount, onMounted } from 'vue';
import { getDashboard } from '@/api/storageinfo'
import { getNewPort } from '@/api/signalinfo'
import { number } from 'echarts'
import CampTimeLineVue from './components/camptimeline/CampTimeLine.vue'
import CampTimeLine from './components/camptimeline/CampTimeLine.vue'
</script>
 <template>
  <div class="dashboard-container">
   <!-- 顶部数据【炮号、轮次号、时间】 -->
   <el-descriptions  :column="4" size="large" border>
    <el-descriptions-item align="center" size="large">
      <template #label>
        <span class="top-label">ShotNo</span>
      </template>
      <span class="top-text">{{shotNum}}</span>
    </el-descriptions-item>
    <el-descriptions-item align="center" size="large">
      <template #label>
        <span class="top-label">Campaign</span>
      </template>
      <span class="top-text">{{campaign}}</span>
    </el-descriptions-item>
    <el-descriptions-item align="center" size="large">
      <template #label>
        <span class="top-label">Status</span>
      </template>
      <span class="top-text">{{camstatus}}</span>
    </el-descriptions-item>
    <el-descriptions-item align="center" size="large">
      <template #label>
        <span class="top-label">Datetime</span>
      </template>
      <span class="top-text">{{ dateTime }}</span>
    </el-descriptions-item>
  </el-descriptions>
  
<!-- 有效炮号、存储记录数 -->
   <el-row :gutter="20" class="card-panel__col">
      <el-col :span="6" class="card-panel__col">
        <div class="card-panel">
          <div class="card-panel-icon-wrapper icon-people">
            <svg-icon icon-class="number" class-name="card-panel-icon-wrapper" />
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">Valid Shot Total</div>
            <div class="card-panel-num">{{activateShotNum}}</div>
          </div>
        </div>
      </el-col>
      <el-col :span="6" class="card-panel__col">
        <div class="card-panel">
          <div class="card-panel-icon-wrapper icon-message">
            <svg-icon icon-class="number" class-name="card-panel-icon-wrapper" />
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">Signal Record Total</div>
            <div class="card-panel-num">{{signalinfoTotal}}</div>
          </div>
        </div>
      </el-col>
      <!-- 数据库存储信息 -->
      <el-col :span="6" class="card-panel__col">
        <div class="card-panel">
          <div class="card-panel-icon-wrapper icon-money">
            <svg-icon icon-class="monitor" class-name="card-panel-icon" />
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">MDSPlus Data Total</div>
            <div class="card-panel-num">{{filesize}}</div>
          </div>
        </div>
      </el-col>
      <el-col :span="6" class="card-panel__col">
        <div class="card-panel">
          <div class="card-panel-icon-wrapper icon-money">
            <svg-icon icon-class="monitor" class-name="card-panel-icon" />
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">SelfDAQ Data Total</div>
            <div class="card-panel-num">{{selfdaqfs}}</div>
          </div>
        </div>
      </el-col>
      <!-- 服务器存储量信息 -->
      <el-col :span="6" class="card-panel__col">
        <div class="card-panel">
          <div class="card-panel-icon-wrapper icon-people">
            <svg-icon icon-class="storagesum" class-name="card-panel-icon-wrapper" />
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">Storage Total</div>
            <div class="card-panel-num">{{storagesum}}</div>
          </div>
        </div>
      </el-col>
      <el-col :span="6" class="card-panel__col">
        <div class="card-panel">
          <div class="card-panel-icon-wrapper icon-people">
            <svg-icon icon-class="monitor" class-name="card-panel-icon-wrapper" />
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">Storage Used Total</div>
            <div class="card-panel-num">{{storageused}}</div>
          </div>
        </div>
      </el-col>
      <el-col :span="6" class="card-panel__col">
        <div class="card-panel">
          <div class="card-panel-icon-wrapper icon-people">
            <svg-icon icon-class="monitor" class-name="card-panel-icon-wrapper" />
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">Storage Avail Total</div>
            <div class="card-panel-num">{{storageavail}}</div>
          </div>
        </div>
      </el-col>
      <el-col :span="6" class="card-panel__col">
        <div class="card-panel">
          <div class="card-panel-icon-wrapper icon-people">
            <svg-icon icon-class="storagerate" class-name="card-panel-icon-wrapper" />
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">Storage Used Rate</div>
            <div class="card-panel-num">{{storagerate}}</div>
          </div>
        </div>
      </el-col>
      <!-- 用户信息 -->
      <el-col :span="6" class="card-panel__col">
        <div class="card-panel">
          <div class="card-panel-icon-wrapper icon-people">
            <svg-icon icon-class="uv" class-name="card-panel-icon" />
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">Total User</div>
            <div class="card-panel-num">{{userSum}}</div>
          </div>
        </div>
      </el-col>
      <el-col :span="6" class="card-panel__col">
        <div class="card-panel">
          <div class="card-panel-icon-wrapper icon-people">
            <svg-icon icon-class="nomachine" class-name="card-panel-icon" />
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">Gate Online</div>
            <div class="card-panel-num">{{gateAcc}}</div>
          </div>
        </div>
      </el-col>
      <el-col :span="6" class="card-panel__col">
        <div class="card-panel">
          <div class="card-panel-icon-wrapper icon-people">
            <svg-icon icon-class="udaonline" class-name="card-panel-icon" />
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">MDSPlus Online</div>
            <div class="card-panel-num">{{mdsAcc}}</div>
          </div>
        </div>
      </el-col>
      <el-col :span="6" class="card-panel__col">
        <div class="card-panel">
          <div class="card-panel-icon-wrapper icon-people">
            <svg-icon icon-class="usernum" class-name="card-panel-icon" />
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">UDAClient Online</div>
            <div class="card-panel-num">{{udaAcc}}</div>
          </div>
        </div>
      </el-col>
    </el-row>
    <div class="timeline-container">
        <CampTimeLine
          id="campTimeLine"
        />
    </div> 
</div>
</template>
<style lang="scss" scoped>
.timeline-container {
  background: #ffffff;
  position: relative;
  top: 60px;
  height: calc(100vh - 500px);
}
.dashboard-container {
  padding: 10px;
  background-color: rgb(255, 255, 255);
  position: relative;
  .card-panel__col {
    // padding-right: 100px !important;
    top: 20px;
    margin-bottom: 5px;
  }
  .card-panel {
    height: 90px;
    cursor: pointer;
    font-size: 12px;
    position: relative;
    overflow: hidden;
    color: #666;
    background: #fff;
    box-shadow: 4px 4px 40px rgba(0, 0, 0, 0.05);
    border-color: rgba(0, 0, 0, 0.05);
    &:hover {
      .card-panel-icon-wrapper {
        color: #fff;
      }
      .icon-people {
        background: #40c9c6;
      }
      .icon-message {
        background: #36a3f7;
      }
      .icon-money {
        background: #f4516c;
      }
      .icon-shopping {
        background: #34bfa3;
      }
    }
    .icon-people {
      color: #40c9c6;
      .svg-icon {
        width: 4em !important;
        height: 4em !important;
      }
    }

    .icon-message {
      color: #36a3f7;
      .svg-icon {
        width: 4em !important;
        height: 4em !important;
      }
    }

    .icon-money {
      color: #f4516c;

      .svg-icon {
        width: 4em !important;
        height: 4em !important;
      }
    }

    .icon-shopping {
      color: #34bfa3;

      .svg-icon {
        width: 4em !important;
        height: 4em !important;
      }
    }

    .card-panel-icon-wrapper {
      width: min-content;
      float: left;
      margin: 5px 5px 5px 5px;
      padding: 15px;
      transition: all 0.38s ease-out;
      border-radius: 6px;
    }

    .card-panel-description {
      float: right;
      font-weight: bold;
      margin: 18px 30px 18px 2px;

      .card-panel-text {
        line-height: 18px;
        color: rgba(0, 0, 0, 0.45);
        font-size: 16px;
        margin-bottom: 12px;
      }

      .card-panel-num {
        font-size: 20px;
        text-align: right;
      }
    }
  }
}
.top-label{
  font-size: 20px; 
  color: dodgerblue;
}
.top-text{
  font-size: 20px; 
}


</style>

function beforeDestroy() {
  throw new Error('Function not implemented.')
}

