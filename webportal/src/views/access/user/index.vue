<template>
    <div class="dashboard-container">
     <el-row :gutter="20" class="card-panel__col">
      <el-col :span="6" class="card-panel__col">
          <div class="card-panel">
            <div class="card-panel-icon-wrapper icon-message">
              <svg-icon icon-class="uv" class-name="card-panel-icon-wrapper" />
            </div>
            <div class="card-panel-description">
              <div class="card-panel-text">Sum Users</div>
              <div class="card-panel-num">{{userSum}}</div>
            </div>
          </div>
        </el-col>
        <el-col :span="6" class="card-panel__col">
          <div class="card-panel">
            <div class="card-panel-icon-wrapper icon-people">
              <svg-icon icon-class="indexuser" class-name="card-panel-icon-wrapper" />
            </div>
            <div class="card-panel-description">
              <div class="card-panel-text">ASIPP Users</div>
              <div class="card-panel-num">{{interuser}}</div>
            </div>
          </div>
        </el-col>
        <el-col :span="6" class="card-panel__col">
          <div class="card-panel">
            <div class="card-panel-icon-wrapper icon-message">
              <svg-icon icon-class="external" class-name="card-panel-icon-wrapper" />
            </div>
            <div class="card-panel-description">
              <div class="card-panel-text">External Users</div>
              <div class="card-panel-num">{{exteruser}}</div>
            </div>
          </div>
        </el-col>
      </el-row>
      <el-row :gutter="20" class="card-panel__col">
        
      </el-row>
      <UserPig
            id="userPig"
            height="750%" width="100%"
        />
  </div>
  </template>  
<script setup lang="ts">
  import { stringifyQuery } from 'vue-router'
  import { onMounted, reactive, ref, toRefs } from 'vue';
  import SvgIcon from '@/components/SvgIcon/index.vue';
  import UserPig from './userpig/UserPig.vue';
import { getUserTabInfo } from '@/api/access';
  const state = reactive({
    userSum:{} as number,
    interuser:{} as number,
    exteruser:{} as number
  });
  const {userSum,interuser,exteruser} = toRefs(state);
  function getUserInfo() {
    getUserTabInfo().then((data) => {
        state.interuser = data.data[0]
        state.exteruser = data.data[1]
        state.userSum = data.data[2]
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
      // top: 5px;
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
</style>