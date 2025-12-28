<template>
    <div class="dashboard-container">
     <el-row :gutter="20" class="card-panel__col">
      <el-col :span="6" class="card-panel__col">
          <div class="card-panel">
            <div class="card-panel-icon-wrapper icon-people">
              <svg-icon icon-class="uv" class-name="card-panel-icon-wrapper" />
            </div>
            <div class="card-panel-description">
              <div class="card-panel-text">CS Users Sum</div>
              <div class="card-panel-num">
                <div class="card-panel-time">{{ gatedata.at(0)?.ctime}} : </div>
               {{ gatedata.at(0)?.userSum}}
              </div>
            </div>
          </div>
        </el-col>
      </el-row>
      <el-row :gutter="20" class="card-panel__col">
      <el-col :span="6" class="card-panel__col">
          <div class="card-panel">
            <div class="card-panel-icon-wrapper icon-people">
              <svg-icon icon-class="usernum" class-name="card-panel-icon-wrapper" />
            </div>
            <div class="card-panel-description">
              <div class="card-panel-text">cs1 : {{ gatedata.at(1)?.nodeId}}</div>
              <div class="card-panel-num">
                <div class="card-panel-time">{{ gatedata.at(1)?.ctime}} : </div>
                {{ gatedata.at(1)?.userSum}}</div>
            </div>
          </div>
        </el-col>
        <el-col :span="6" class="card-panel__col">
          <div class="card-panel">
            <div class="card-panel-icon-wrapper icon-message">
              <svg-icon icon-class="usernum" class-name="card-panel-icon-wrapper" />
            </div>
            <div class="card-panel-description">
              <div class="card-panel-text">cs2 : {{ gatedata.at(2)?.nodeId}}</div>
              <div class="card-panel-num">
                <div class="card-panel-time">{{ gatedata.at(2)?.ctime}} : </div>
                {{ gatedata.at(2)?.userSum}}</div>
            </div>
          </div>
        </el-col>
        <el-col :span="6" class="card-panel__col">
          <div class="card-panel">
            <div class="card-panel-icon-wrapper icon-people">
              <svg-icon icon-class="usernum" class-name="card-panel-icon-wrapper" />
            </div>
            <div class="card-panel-description">
              <div class="card-panel-text">cs3 : {{ gatedata.at(3)?.nodeId}}</div>
              <div class="card-panel-num">
                <div class="card-panel-time">{{ gatedata.at(3)?.ctime}} : </div>
                {{ gatedata.at(3)?.userSum}}</div>
            </div>
          </div>
        </el-col>
        <el-col :span="6" class="card-panel__col">
          <div class="card-panel">
            <div class="card-panel-icon-wrapper icon-message">
              <svg-icon icon-class="usernum" class-name="card-panel-icon-wrapper" />
            </div>
            <div class="card-panel-description">
              <div class="card-panel-text">cs4 : {{ gatedata.at(4)?.nodeId}}</div>
              <div class="card-panel-num">
                <div class="card-panel-time">{{ gatedata.at(4)?.ctime}} : </div>
               {{ gatedata.at(4)?.userSum}}</div>
            </div>
          </div>
        </el-col>
        <el-col :span="6" class="card-panel__col">
          <div class="card-panel">
            <div class="card-panel-icon-wrapper icon-people">
              <svg-icon icon-class="usernum" class-name="card-panel-icon-wrapper" />
            </div>
            <div class="card-panel-description">
              <div class="card-panel-text">cs5 : {{ gatedata.at(5)?.nodeId}}</div>
              <div class="card-panel-num">
                <div class="card-panel-time">{{ gatedata.at(5)?.ctime}} : </div>
                {{ gatedata.at(5)?.userSum}}</div>
            </div>
          </div>
        </el-col>
        <el-col :span="6" class="card-panel__col">
          <div class="card-panel">
            <div class="card-panel-icon-wrapper icon-message">
              <svg-icon icon-class="usernum" class-name="card-panel-icon-wrapper" />
            </div>
            <div class="card-panel-description">
              <div class="card-panel-text">cs6 : {{ gatedata.at(6)?.nodeId}}</div>
              <div class="card-panel-num">
                <div class="card-panel-time">{{ gatedata.at(6)?.ctime}} : </div>
                {{ gatedata.at(6)?.userSum}}</div>
            </div>
          </div>
        </el-col>
        <el-col :span="6" class="card-panel__col">
          <div class="card-panel">
            <div class="card-panel-icon-wrapper icon-people">
              <svg-icon icon-class="usernum" class-name="card-panel-icon-wrapper" />
            </div>
            <div class="card-panel-description">
              <div class="card-panel-text">cs7 : {{ gatedata.at(7)?.nodeId}}</div>
              <div class="card-panel-num">
                <div class="card-panel-time">{{ gatedata.at(7)?.ctime}} : </div>
                {{ gatedata.at(7)?.userSum}}</div>
            </div>
          </div>
        </el-col>
        <el-col :span="6" class="card-panel__col">
          <div class="card-panel">
            <div class="card-panel-icon-wrapper icon-message">
              <svg-icon icon-class="usernum" class-name="card-panel-icon-wrapper" />
            </div>
            <div class="card-panel-description">
              <div class="card-panel-text">cs8 : {{ gatedata.at(8)?.nodeId}}</div>
              <div class="card-panel-num">
                <div class="card-panel-time">{{ gatedata.at(8)?.ctime}} : </div>
                {{ gatedata.at(8)?.userSum}}</div>
            </div>
          </div>
        </el-col>
      </el-row>
      <CsPig
            id="csPig"
            height="500%" width="100%"
        />
  </div>
  </template>  
<script setup lang="ts">
import CsPig from './cspig/CsPig.vue';
// 组件引用
import { stringifyQuery } from 'vue-router'
import SvgIcon from '@/components/SvgIcon/index.vue';
import { onMounted, reactive, ref, toRefs } from 'vue';
import { getCsTabInfo } from '@/api/access';
import { dataTool } from 'echarts';
import { NodeData } from '@/api/access/type';
const state = reactive({
  gatedata:[] as NodeData[]
});
const {gatedata} = toRefs(state);
function getUserInfo() {
  getCsTabInfo().then((data) => {
    state.gatedata = data.data
  })
}
onMounted(() => {
  getUserInfo()
});
</script>
  <style lang="scss" scoped>
  .dashboard-container {
    padding: 10px;
    background-color: rgb(255, 255, 255);
    position: relative;
    .card-panel__col {
      // padding-right: 100px !important;
      top: 10px;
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
        .card-panel-time {
          color: rgba(0, 0, 0, 0.45);
          font-size: 16px;
          display:inline;
        }
        .card-panel-num {
          font-size: 20px;
          text-align: right;
          display:inline;
        }
      }
    }
  } 
</style>