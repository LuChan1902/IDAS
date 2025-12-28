import { createRouter, createWebHashHistory, RouteRecordRaw} from 'vue-router';
import useStore from '@/store';

export const Layout = () => import('@/layout/index.vue');

// 参数说明: https://panjiachen.github.io/vue-element-admin-site/guide/essentials/router-and-nav.html
// 静态路由
export const constantRoutes: Array<RouteRecordRaw> = [
// export const constantRoutes = [
  {
    path: '/redirect',
    component: Layout,
    meta: { hidden: true },
    children: [
      {
        path: '/redirect/:path(.*)',
        component: () => import('@/views/redirect/index.vue'),
      },
    ],
  },

  {
    path: '/login',
    component: () => import('@/views/login/index.vue'),
    meta: { hidden: true },
  },
  {
    path: '/404',
    component: () => import('@/views/error-page/404.vue'),
    meta: { hidden: true },
  },
  {
    path: '/',
    component: Layout,
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        component: () => import('@/views/dashboard/index.vue'),
        name: 'IDAS Dashboard',
        meta: { title: 'dashboard', icon: 'homepage', affix: true },
      }
      ,
      {
        path: '401',
        component: () => import('@/views/error-page/401.vue'),
        meta: { hidden: true },
      }
    ],
  },
  {
    path: '/logbook',
    component: Layout,
    // redirect: 'http://logbook.ipp.ac.cn/',
    children:[
      {
        // path: "http://202.127.205.61",
        path: "http://202.127.204.29/logbook",
        component: () => import('@/views/logbook/list/index.vue'),
        meta: { title: 'Logbook', icon: 'link'}, 
      },
    ]
  },
  {
    path: '/EngData',
    component: Layout,
    children:[
      {
        // path: 'http://202.127.204.30/',
        path: 'http://202.127.204.30/engdata',
        component: () => import('@/views/logbook/list/index.vue'),
        meta: { title: 'EngData', icon: 'link'},
      },
    ]
  },
  {
    path: '/UDAClient',
    component: Layout,
    children:[
      {
        path: 'http://202.127.204.41:8080/udaclient/',
        component: () => import('@/views/logbook/list/index.vue'),
        meta: { title: 'UDAClient', icon: 'link'},
      },
    ]
  },
  {
    path: '/EastVod',
    component: Layout,
    children:[
      {
        path: 'http://202.127.204.31:8888/eastvideo/',
        component: () => import('@/views/logbook/list/index.vue'),
        meta: { title: 'EastVod', icon: 'link'},
      },
    ]
  },
  // {
  //   path: '/East3D',
  //   component: Layout,
  //   children:[
  //     {
  //       path: '',
  //       component: () => import('@/views/logbook/list/index.vue'),
  //       meta: { title: 'East3D', icon: 'link'},
  //     },
  //   ]
  // },
  {
    path: '/campaign',
    component: Layout,
    redirect:"/dash",
    meta: { title: 'CampaignInfo', icon: 'form' },
    children: [
      {
        path: 'dash',
        name: 'CampaignInfo',
        component: () => import('@/views/campaignlist/index.vue'),
        meta: { title: 'CampaignList', icon: 'datatable' }
      },
      {
        path: 'sysstatus',
        name: 'sysstatus',
        component: () => import('@/views/campaignlist/systatus/index.vue'),
        meta: {title: 'SysStatus', icon: 'line_chart' }
      },
    ]
  },
  {
    path: '/shotinfo',
    component: Layout,
    meta: {title: 'ShotInfo', icon: 'datastatis' },
    redirect:"/metadatalist",
    children: [
      {
        path: 'metadatalist',
        name: 'metadatalist',
        component: () => import('@/views/shotinfo/metadatalist/index.vue'),
        meta: {title: 'ShotList', icon: 'chi_dashboard' }
      },
      {
        path: 'shotnoinfo',
        name: 'shotnoinfo',
        component: () => import('@/views/campaignlist/shotinfo/index.vue'),
        meta: { title: 'ShotNoInfo', icon: 'line_chart' }
      },
      {
        path: 'pulseinfo',
        name: 'pulseinfo',
        component: () => import('@/views/campaignlist/pulse/index.vue'),
        meta: { title: 'PulseInfo', icon: 'line_chart' }
      },
      {
        path: 'ipinfo',
        name: 'ipinfo',
        component: () => import('@/views/campaignlist/ip/index.vue'),
        meta: { title: 'IpInfo', icon: 'line_chart' }
      },
      {
        path: 'meta',
        name: 'MetaData',
        component: () => import('@/views/database/meta/index.vue'),
        meta: {title: 'MetaData Map', icon: 'ac' }
      }
    ]
  },
  {
    path: '/userinfo',
    component: Layout,
    redirect:"/",
    children: [
      {
        path: '',
        name: 'UserInfo',
        component: () => import('@/views/user/index.vue'),
        meta: {title: 'UserInfo', hidden:true }
      }
    ]
  },
  {
    path: '/othersysinfo',
    component: Layout,
    redirect:"/",
    children: [
      {
        path: '',
        name: 'SelfDAQ Sys',
        component: () => import('@/views/database/SelfDAQ/table.vue'),
        meta: {title: 'SelfDAQ Sys', hidden:true }
      }
    ] 
  },
  {
    path: '/signalinfo',
    component: Layout,
    redirect:"/dash",
    meta: { title: 'SignalInfo', icon: 'form' },
    children: [
      {
        path: 'dash',
        name: 'sgdash',
        component: () => import('@/views/signal/dash/index.vue'),
        meta: {title: 'DashBoard', icon: 'chi_dashboard'},
      },
      {
        path: 'list',
        name: 'signallist',
        component: () => import('@/views/signal/index.vue'),
        meta: {title: 'SignalList',  icon: 'datatable' },
      },
    ]
  },
  {
    path: '/databaseinfo',
    component: Layout,
    meta: {title: 'Databaselnfo', icon: 'datastatis' },
    redirect:"/dash",
    children: [
      {
        path: 'dash',
        name: 'ddash',
        component: () => import('@/views/database/dash/index.vue'),
        meta: {title: 'DashBoard', icon: 'chi_dashboard' }
      },
      {
        path: 'mdstree',
        name: 'mdstree',
        component: () => import('@/views/database/shotcount/mdstree.vue'),
        meta: {title: 'MDSPlus List', icon: 'datatable' }
      },
      {
        path: 'mds',
        name: 'mdsdata',
        component: () => import('@/views/database/index.vue'),
        meta: {title: 'MDSPlus Data', icon: 'line_chart' }
      },
      {
        path: 'mdsm',
        name: 'MDSPlus Streaming',
        component: () => import('@/views/database/mdstream/index.vue'),
        meta: {title: 'MDSPlus Stream', icon: 'line_chart' }
      },
      {
        path: 'stream',
        name: 'Datastreaming',
        component: () => import('@/views/database/stream/index.vue'),
        meta: {title: 'MDSPlus RTStream', icon: 'datastream' }
      },
      {
        path: 'daqtree',
        name: 'SelfdaqTree Data',
        component: () => import('@/views/database/SelfDAQ/table.vue'),
        meta: {title: 'SelfDAQ List', icon: 'datatable' }
      },
      {
        path: 'daq',
        name: 'SelfDAQ Data',
        component: () => import('@/views/database/SelfDAQ/index.vue'),
        meta: {title: 'SelfDAQ Data', icon: 'line_chart' }
      }
    ]
  },
  {
    path: '/storageinfo',
    component: Layout,
    meta: {title: 'Storagelnfo', icon: 'datastatis' },
    redirect:"/dash",
    children: [
      {
        path: 'dash',
        name: 'sdash',
        component: () => import('@/views/storage/dash/index.vue'),
        meta: {title: 'DashBoard', icon: 'chi_dashboard' }
      },
      {
        path: 'mds',
        name: 'MDSPlus Data',
        component: () => import('@/views/storage/pigchart/index.vue'),
        meta: {title: 'Storage Distribution', icon: 'line_chart' }
      },
      {
        path: 'list',
        name: 'storagelist',
        component: () => import('@/views/storage/list/index.vue'),
        meta: {title: 'Storage List', icon: 'datatable' }
      },
    ]
  },
  {
    path: '/accessinfo',
    component: Layout,
    meta: {title: 'AccessInfo', icon: 'order' },
    redirect:"/user",
    children: [
      {
        path: 'user',
        name: 'Total Users',
        component: () => import('@/views/access/user/index.vue'),
        meta: {title: 'Users',  icon: 'peoples'  }
      },
      {
        path: 'gate',
        name: 'Gate Online',
        component: () => import('@/views/access/gate/index.vue'),
        meta: {title: 'Gate Online', icon: 'gate' }
      },
      {
        path: 'cs',
        name: 'CS Online',
        component: () => import('@/views/access/cs/index.vue'),
        meta: {title: 'CS Online', icon: 'online1' }
      },
      {
        path: 'mds',
        name: 'MDS Online',
        component: () => import('@/views/access/mds/index.vue'),
        meta: {title: 'MDSplus Online', icon: 'online' }
      },
    ]
  },
  {
    path: '/api',
    component: Layout,
    children:[
      {
        path: 'https://202.127.204.11/docs',
        component: () => import('@/views/logbook/list/index.vue'),
        meta: { title: 'UDA API', icon: 'link'},
      },
    ]
  },
  {
    path: '/help',
    component: Layout,
    redirect:"/",
    children: [
      {
        path: '',
        name: 'HELP',
        component: () => import('@/views/help/index.vue'),
        meta: {title: 'HELP',  icon: 'help'  }
      }
    ]
  },
  // {
  //   path: '/text',
  //   component: Layout,
  //   redirect:"/",
  //   children: [
  //     {
  //       path: '',
  //       name: 'TEXT',
  //       component: () => import('@/views/api/index.vue'),
  //       meta: {title: 'TEXT',  icon: 'help'  }
  //     }
  //   ]
  // },
];
// 创建路由
const router = createRouter({
  history: createWebHashHistory(),
  routes: constantRoutes as RouteRecordRaw[],
  // 刷新时，滚动条位置还原
  scrollBehavior: () => ({ left: 0, top: 0 }),
});

// 重置路由
export function resetRouter() {
  const { permission } = useStore();
  permission.routes.forEach((route) => {
    const name = route.name;
    if (name && router.hasRoute(name)) {
      router.removeRoute(name);
    }
  });
}

export default router;
