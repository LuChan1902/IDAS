<script lang="ts">
export default {
  name: 'userinfo',
};
</script>

<script setup lang="ts">
import {
  reactive,
  ref,
  onMounted,
  toRefs,
} from 'vue';

// api
import {
  getUserForm,
  getUserInfo,
  addUser,
  updateUser,
} from '@/api/system/user';
import { listDeptOptions } from '@/api/system/dept';
import {
  ElForm,
  ElMessage,
} from 'element-plus';
import {
  UserForm,
  UserQuery,
  UserType,
} from '@/api/system/user/types';
import { number } from 'echarts';

const dataFormRef = ref(ElForm); // 用户表单
let loginId: number;
const state = reactive({
  // 遮罩层
  loading: true,
  // 选中数组
  id: number,
  // 总条数
  total: 0,
  userList: [] as UserType[],
  dialog: {
    visible: false,
  } as DialogType,
  deptName: undefined,
  // 部门下拉项
  deptOptions: [] as OptionType[],
  // 性别下拉项
  genderOptions: [] as OptionType[],
  // 角色下拉项
  roleOptions: [] as OptionType[],
  formData: {
    status: 1,
  } as UserForm,
  queryParams: {
    pageNum: 1,
    pageSize: 10,
  } as UserQuery,
  rules: {
    username: [{ required: true, message: '用户名不能为空', trigger: 'blur' }],
    nickname: [
      { required: true, message: '用户昵称不能为空', trigger: 'blur' },
    ],
    deptId: [{ required: true, message: '所属部门不能为空', trigger: 'blur' }],
    email: [
      {
        pattern: /\w[-\w.+]*@([A-Za-z0-9][-A-Za-z0-9]+\.)+[A-Za-z]{2,14}/,
        message: '请输入正确的邮箱地址',
        trigger: 'blur',
      },
    ],
    mobile: [
      {
        pattern: /^1[3|4|5|6|7|8|9][0-9]\d{8}$/,
        message: '请输入正确的手机号码',
        trigger: 'blur',
      },
    ],
  },
});

const {
  formData,
  rules,
  deptOptions,
  roleOptions,
} = toRefs(state);


function getLoginUserInfo(){
    getUserInfo().then(({data}) => {
        loginId = data.userId
        getUserForm(loginId).then(({ data }) => {
            formData.value = data;
      });
    })
}

/**
 * 表单提交
 */
function submitForm() {
  dataFormRef.value.validate((valid: any) => {
    if (valid) {
      const userId = state.formData.id;
      if (userId) {
        updateUser(userId, state.formData).then(() => {
          ElMessage.success('修改用户成功');
          closeDialog();
          getLoginUserInfo();
        });
      } else {
        addUser(state.formData).then(() => {
          ElMessage.success('新增用户成功');
          closeDialog();
          getLoginUserInfo();
        });
      }
    }
  });
}

/**
 * 关闭用户弹窗
 */
function closeDialog() {
  // dialog.value.visible = false;
  // dataFormRef.value.resetFields();
  // dataFormRef.value.clearValidate();
}

/**
 * 获取部门下拉项
 */
async function getDeptOptions() {
  listDeptOptions().then((response) => {
    state.deptOptions = response.data;
  });
}

onMounted(() => {
  getDeptOptions();
  getLoginUserInfo();
});
</script>
<template>
<div class="app-container">  
    <el-form
        ref="dataFormRef"
        :model="formData"
        :rules="rules"
        label-width="200px"
      >
        <el-form-item label="UserName" prop="username">
          <el-input
            v-bind:readOnly="formData.username"
            :disabled="true"
            v-model="formData.username"
          />
        </el-form-item>

        <el-form-item label="NickName" prop="nickname">
          <el-input v-bind:readOnly="formData.nickname" :disabled="true" v-model="formData.nickname"/>
        </el-form-item>
        <el-form-item label="Department" prop="deptId">
          <el-tree-select
            v-bind:readOnly="deptOptions"
            v-model="formData.deptId"
            :data="deptOptions"
          />
        </el-form-item>

        <el-form-item label="Mobile" prop="mobile">
          <el-input
            v-model="formData.mobile"
            placeholder="Please input mobile"
            maxlength="11"
          />
        </el-form-item>

        <el-form-item label="E-Mail" prop="email"> 
          <el-input
            v-bind:readOnly="formData.email"
            v-model="formData.email"
            :disabled="true"
            placeholder="Please input E-Mail"
            maxlength="50"
          />
        </el-form-item>

        <el-form-item label="Gender" prop="gender">
          <el-select v-model="formData.gender" placeholder="Select">
            <el-option label="Unknown" :value="0" />
            <el-option label="Male" :value="1" />
            <el-option label="Female" :value="2" />
          </el-select>
        </el-form-item>

        <el-form-item label="ROLE" prop="roleIds">
          <el-select v-model="formData.roleIds" placeholder="Select" :disabled="true">
            <el-option
              v-for="item in roleOptions"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            />
          </el-select>
        </el-form-item>
    </el-form>
    <div class="centered">
       <el-button type="primary" @click="submitForm">Save</el-button>
       <el-button @click="closeDialog">Cancel</el-button>
    </div>

  </div>
</template>
<style lang="scss" scoped>
.centered {
  display: flex;
  align-items: center;
  justify-content: center;
}
</style>
