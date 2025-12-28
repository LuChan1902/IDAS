<template>
  <div class="login-container">
    <el-form
      ref="loginFormRef"
      :model="loginForm"
      :rules="loginRules"
      class="login-form"
      auto-complete="on"
      label-position="left"
    >
      <div class="title-container">
        <h3 class="title">{{ $t('login.title') }}</h3>
        <lang-select class="set-language" />
      </div>

      <el-form-item prop="username">
        <span class="svg-container">
          <svg-icon icon-class="user" />
        </span>
        <el-input
          ref="username"
          v-model="loginForm.username"
          :placeholder="$t('login.username')"
          name="username"
          class="fontsize"
          type="text"
          tabindex="1"
          auto-complete="on"
        />
      </el-form-item>

      <el-tooltip
        :disabled="capslockTooltipDisabled"
        content="Caps lock is On"
        placement="right"
      >
        <el-form-item prop="password">
          <span class="svg-container">
            <svg-icon icon-class="password" />
          </span>
          <el-input
            ref="passwordRef"
            :key="passwordType"
            v-model="loginForm.password"
            :type="passwordType"
            class="fontsize"
            placeholder="Password"
            name="password"
            tabindex="2"
            auto-complete="on"
            @keyup="checkCapslock"
            @blur="capslockTooltipDisabled = true"
            @keyup.enter="handleLogin"
          />
          <span class="show-pwd" @click="showPwd">
            <svg-icon
              :icon-class="passwordType === 'password' ? 'eye' : 'eye-open'"
            />
          </span>
        </el-form-item>
      </el-tooltip>

      <!-- 验证码 -->
      <!-- <el-form-item prop="code">
        <span class="svg-container">
          <svg-icon icon-class="valid_code" />
        </span>
        <el-input
          v-model="loginForm.code"
          auto-complete="off"
          class="fontsize"
          :placeholder="$t('login.code')"
          style="width: 65%"
          @keyup.enter="handleLogin"
        />

        <div class="captcha">
          <img
            :src="verifyCodeImgUrl"
            @click="handleCaptchaGenerate"
            height="38px"
          />
        </div>
      </el-form-item> -->

      <el-button
        size="default"
        :loading="loading"
        type="primary"
        style="width: 100%; height:40px;margin-bottom: 20px;font-size:20px"
        @click.prevent="handleLogin"
        >{{ $t('login.login') }}
      </el-button>

      <el-button
        size="default"
        :loading="loading"
        type="primary"
        style="width: 100%; height:40px;margin-bottom: 10px;margin-left: 0px;font-size:20px;"
        @click.prevent="handleSSOLogin"
      >SSO Login
      </el-button>
    </el-form>

  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref, toRefs, watch, nextTick, watchEffect } from 'vue';

// 组件依赖
import { ElForm, ElInput } from 'element-plus';
import router from '@/router';
import LangSelect from '@/components/LangSelect/index.vue';
import SvgIcon from '@/components/SvgIcon/index.vue';

// 状态管理依赖
import useStore from '@/store';

// API依赖
import { getCaptcha } from '@/api/auth';
import { useRoute } from 'vue-router';
import { LoginForm } from '@/api/auth/types';
import { localStorage } from '@/utils/storage';
const { user } = useStore();
const route = useRoute();

const loginFormRef = ref(ElForm);
const passwordRef = ref(ElInput);

const state = reactive({
  redirect: '',
  loginForm: {
    username: '',
    password: '',
  } as LoginForm,
  loginRules: {
    username: [{ required: true, trigger: 'blur' }],
    password: [
      { required: true, trigger: 'blur', validator: validatePassword },
    ],
  },
  loading: false,
  passwordType: 'password',
  verifyCodeImgUrl: '',
  // 大写提示禁用
  capslockTooltipDisabled: true,
  otherQuery: {},
  clientHeight: document.documentElement.clientHeight,
  showCopyright: true,
});

function validatePassword(rule: any, value: any, callback: any) {
  if (value.length < 6) {
    callback(new Error('The password can not be less than 6 digits'));
  } else {
    callback();
  }
}

const {
  loginForm,
  loginRules,
  loading,
  passwordType,
  verifyCodeImgUrl,
  capslockTooltipDisabled,
  showCopyright,
} = toRefs(state);

function checkCapslock(e: any) {
  const { key } = e;
  state.capslockTooltipDisabled =
    key && key.length === 1 && key >= 'A' && key <= 'Z';
}

function showPwd() {
  if (state.passwordType === 'password') {
    state.passwordType = '';
  } else {
    state.passwordType = 'password';
  }
  nextTick(() => {
    passwordRef.value.focus();
  });
}

function handleLogin() {
  loginFormRef.value.validate((valid: boolean) => {
    if (valid) {
      state.loading = true;
      user
        .login(state.loginForm)
        .then(() => {
          router.push({ path: state.redirect || '/', query: state.otherQuery });
          state.loading = false;
        })
        .catch(() => {
          state.loading = false;
          // handleCaptchaGenerate();
        });
    } else {
      return false;
    }
  });
}

// 获取验证码
// function handleCaptchaGenerate() {
//   getCaptcha().then(({ data }) => {
//     const { img, uuid } = data;
//     verifyCodeImgUrl.value = "data:image/gif;base64," + img;
//     loginForm.value.uuid = uuid;
//   });
// }
const ssoLoginURL = 'http://202.127.205.96:9095/IDAS-auth/oauth';
const client_id = 'IDAS-desktop';
function handleSSOLogin() {
  // 定义单点登录中心的URL


  // 构建单点登录跳转URL，包括登录成功后的回调URL和需要的参数
  const redirectURL = window.location.href; // 当前页面的URL作为回调URL
  
  const ssoRedirectURL = `${ssoLoginURL}/authorize/?client_id=${client_id}&redirect=${encodeURIComponent(redirectURL)}&response_type=code`;

  // 在新窗口中打开单点登录中心的URL
  window.location.href=ssoRedirectURL;
}

// 监听页面URL变化，检查是否包含授权码和状态参数
watchEffect(() => {
  const urlParams = new URLSearchParams(window.location.search);
  const code = urlParams.get('code');
  console.log(code)
  // const status = urlParams.get('status');

  if (code) {
    // 发起请求，交换授权码和状态为访问令牌
    exchangeCodeForToken(code);
  }
});

async function exchangeCodeForToken(code: string) {
  try {
    const formData = new FormData();
    formData.append('grant_type', 'authorization_code');
    formData.append('client_id', client_id);
    formData.append('client_secret', 'IDAS');
    formData.append('code', code);
    // 发起请求，将授权码和状态交换为访问令牌
    const response = await fetch(ssoLoginURL+'/token', {
      method: 'POST',
      headers: {
        // 'Content-Type': 'application/x-www-form-urlencoded',
        Authorization: 'Basic SURBUy1kZXNrdG9wOklEQVM=', 
      },
      body: formData
    });

    if (response.ok) {
      const data = await response.json();
      const accessToken = data.token_type + ' ' + data.access_token;
      localStorage.set('token', accessToken);
      window.location.href = '/#';
      // 使用获取到的访问令牌进行进一步的操作，例如存储到本地或发送到后端验证
      // 清除URL中的授权码和状态参数
      window.history.replaceState({}, document.title, window.location.pathname);
    } else {
      // 处理请求失败的情况
      console.error('Failed to exchange code for token');
    }
  } catch (error) {
    console.error('Error exchanging code for token:', error);
  }
}
watch(
  route,
  () => {
    const query = route.query;
    if (query) {
      state.redirect = query.redirect as string;
      state.otherQuery = getOtherQuery(query);
    }
  },
  {
    immediate: true,
  }
);

function getOtherQuery(query: any) {
  return Object.keys(query).reduce((acc: any, cur: any) => {
    if (cur !== 'redirect') {
      acc[cur] = query[cur];
    }
    return acc;
  }, {});
}

onMounted(() => {
  // handleCaptchaGenerate();
  window.onresize = () => {
    if (state.clientHeight > document.documentElement.clientHeight) {
      state.showCopyright = false;
    } else {
      state.showCopyright = true;
    }
  };
});
</script>

<style lang="scss">
$bg: #f0f2f7;
$light_gray: #140101;
$cursor: #180101;

/* reset element-ui css */
.login-container {
  .fontsize {
    font-size:20px
  }
  .title-container {
    position: relative;

    .title {
      font-size: 26px;
      color: $light_gray;
      margin: 0px auto 40px auto;
      text-align: center;
      font-weight: bold;
    }

    .set-language {
      color: 529df3;
      position: absolute;
      top: 3px;
      font-size: 18px;
      right: 0px;
      cursor: pointer;
    }
  }

  .el-input {
    display: inline-block;
    height: 36px;
    width: 85%;
    .el-input__wrapper {
      padding: 0;
      background: transparent;
      box-shadow: none;
      .el-input__inner {
        background: transparent;
        border: 0px;
        -webkit-appearance: none;
        border-radius: 0px;
        color: $light_gray;
        height: 36px;
        caret-color: $cursor;

        &:-webkit-autofill {
          box-shadow: 0 0 0px 1000px $bg inset !important;
          -webkit-text-fill-color: $cursor !important;
        }
      }
    }
  }

  .el-input__inner {
    &:hover {
      border-color: var(--el-input-hover-border, var(--el-border-color-hover));
      box-shadow: none;
    }

    box-shadow: none;
  }

  .el-form-item {
    border: 1px solid rgba(255, 255, 255, 0.1);
    background: rgba(0, 0, 0, 0.1);
    border-radius: 5px;
    color: #110000;
  }

  .copyright {
    width: 100%;
    position: absolute;
    bottom: 0;
    font-size: 12px;
    text-align: center;
    color: #cccccc;
  }
}
</style>

<style lang="scss" scoped>
$bg: #f1f3f5;
$dark_gray: #889aa4;
$light_gray: #eee;

.login-container {
  min-height: 100%;
  width: 100%;
  background-color: $bg;
  overflow: hidden;

  .login-form {
    position: relative;
    width: 35%;
    top: 100px;
    max-width: 100%;
    padding: 50px 35px 50px;
    margin: 0 auto;
    overflow: hidden;
    border: 1px solid #529df3;
  }

  .tips {
    font-size: 14px;
    color: #130101;
    margin-bottom: 10px;

    span {
      &:first-of-type {
        margin-right: 16px;
      }
    }
  }

  .svg-container {
    padding: 10px 20px;
    color:#080000;
    vertical-align: middle;
    width: 35px;
    display: inline-block;
  }

  .title-container {
    position: relative;

    .title {
      font-size: 25px;
      color: #080000;
      margin: 0px auto 40px auto;
      text-align: center;
      font-weight: bold;
    }
  }

  .show-pwd {
    position: absolute;
    right: 10px;
    top: 10px;
    font-size: 20px;
    color: $dark_gray;
    cursor: pointer;
    user-select: none;
  }

  .captcha {
    position: absolute;
    right: 0;
    top: 5;
    img {
      height: 42px;
      cursor: pointer;
      vertical-align: middle;
    }
  }
}
</style>
