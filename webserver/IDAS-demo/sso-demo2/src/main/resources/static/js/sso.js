const FULL_CHARTER = 'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopgrstuvwxyz';
//应用id
let clientId = 'demo2';
//授权中心地址
let uaaUri = 'http://202.127.205.60:9095/IDAS-auth/oauth/';

function getAuthorizeUri(state,url) {
    sessionStorage.setItem("visitUri", url);
    sessionStorage.setItem("state", state);
    return uaaUri+'authorize?client_id='+clientId+'&redirect_uri=http://127.0.0.1:5000/callback.html&response_type=code&state='+state;
}

function getLogoutUri(accessToken) {
    return uaaUri+'remove/token?redirect_uri=http://127.0.0.1:5000/index.html&access_token='+accessToken;
}

function getUserInfo(accessToken) {
    return 'http://127.0.0.1:5000/user?access_token='+accessToken;
}

function getState() {
    let state='';
    for (let i = 0; i < 6; i++) {
        state += FULL_CHARTER[Math.floor(Math.random() * 52)];
    }
    return state;
}

/**
 * 获取url参数
 */
function getQueryVariable(variable) {
    var query = window.location.search.substring(1);
    var vars = query.split("&");
    for (var i=0;i<vars.length;i++) {
        var pair = vars[i].split("=");
        if(pair[0] == variable){return pair[1];}
    }
    return '';
}