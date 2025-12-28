desktopApp = {
	buttonCount: 1,
	curtoken:'',
	init: function(){
		webix.env.codebase = "./";
		//等同于win图表菜单栏，注释后没有下方菜单栏setActiveWindow
		this.createLayout();
		this.createToolbar();
		this.getToken();
		this.getCurrentPortNum();
		setInterval(this.getCurrentPortNum, 10000);
		// //右下角时间参数
		this.startTime();
		// //控制win图标的行为，注释后不展示菜单界面
		this.createMenu();
		webix.attachEvent("onFocusChange", function(view){
			if(view){
				var win = view.getTopParentView();
				// filemanager case
				if(win.getParentView())
					win = win.getParentView().getTopParentView();
				var id = win.config.id;
				if(id.indexOf("_win") != -1){
					desktopApp.setActiveWindow(id);
				}
			}
		});
	},
	getToken(){
		curtoken = localStorage.getItem("token")
		if(null == curtoken || "" == curtoken){
			var s = window.location.href
			var urllist = s.split("?")[1]
			var codelist = urllist.split("=")
			codeNum = codelist[1]
			this.getTokenByCode(codeNum)
		}
		return curtoken
	},
	getTokenByCode(code){
		webix.ajax().headers({
			Authorization:'Basic SURBUy1kZXNrdG9wOklEQVM='
		}).post("http://localhost:9095/IDAS-auth/oauth/token",{grant_type:"authorization_code",code:code,client_id:"IDAS-desktop",client_secret:"IDAS"}).then(
			data => {
				tokendata = data.json().data
				const accessToken = tokendata.token_type + ' ' + tokendata.access_token;
				localStorage.setItem("token",accessToken)
				sessionStorage.setItem("token",accessToken)
			})
	},
	getCurrentPortNum:function (){
		webix.ajax().headers({
			Authorization:curtoken
		}).get("http://localhost:9095/IDAS-logbook/pcstree/getCurrentTreeShot").then(function (data){
			this.$$("getCurrentPort").parse({value:data.json().data})
		})
	},
	//登录注销
	createLayout: function(){
		webix.ui({
			id: "screens",
			animate: true,
			css:"screen-position",
			cells:[
				{
					view:"layout",
					//main界面
					id: "main",
					css:"desktop-layout",
					type: "clean",
					cols:[
						{
							//桌面图标，名字图片的设定
							view: "list",
							id: "desktop",
							width: 100,
							css:"desktop-items",
							type: {
								height: 100,
								template: "<div class='desktop-item-inner'><img src='/static#image#'><div class='desktop-icons'> #title#</div></div>",
								css:"desktop-item"
							},
							select: "multiselect",
							drag: true,
							// copy的内容是桌面图标名字等元素
							data: webix.copy(desktop_icons),
							on: {
								// 双击,此处省略后，双击没有反应
								onItemDblClick:(name)=>{
									if(name == "a_UDA"){
										window.location.href = "http://202.127.204.41:8080/udaclient/"
									}
									else if(name =="a_EngineeringData"){
										window.location.href = "http://202.127.204.30"
									}
									else {
										desktopApp.wins.showApp(name)
									}
								}
							}
						},
						{},
						{},
						{
							rows:[
								{
									view: "scrollview",scroll: "y",
									body:{
										type:"space",
										rows:[
											{type:"header", id:"getCurrentPort", template:"Current Shot&nbsp#&nbsp:&nbsp #value#",height:40,css:"rank",
											},
											//图像
											{}
										]},},
								{}
							]
						},
					]
				},
			]
		});
	},
	//singIn这个函数应该可以修改，就是界面锁定后点击Sign in，可以跳转界面，通过另一个界面登录即可成功。
	// signIn: function(){
	// 	webix.ajax().post('http://localhost:8888/login',{name:$$("name").getValue().toString(),password:$$("password").getValue().toString()}).then(function (text) {
	// 				//成功登录后显示主界面
	// 		if(text.text() != ''){
	// 			localStorage.setItem('access_user',JSON.stringify(text.text()))
	// 			webix.$$('sign-in').hide();
	// 			desktopApp.createLayout();
	// 			desktopApp.createMenu();
	// 			desktopApp.createToolbar();
	// 			desktopApp.startTime();
	//
	// 			//
	// 			// webix.$$('screens').show();
	// 			// //成功登录后显示底部功能条
	// 			// webix.$$('toolbar').show();
	// 		}
	// 		else{
	// 			//1000ms
	// 			webix.message({ type:"error", text:"Username or password error" ,expire: 1500});
	// 			desktopApp.clearinput();
	// 		}
	// 	})
	// },
	// clearinput:function () {
	// 	$$("name").setValue();
	// 	$$("password").setValue();
	// },
	signOut: function(){
		//退出登录，原本打开的第三方app就要关闭
		desktopApp.wins.hideAllWindows();
		extraApp.destroyApp();
		webix.$$('screens').hide();
		webix.$$("toolbar").hide();
		// webix.$$("sign-in").show();
		// 隐藏全部页面，展示已锁定字样页面，后续应该是提示登录界面
	},
	//展示底部工具栏用的，效果同win
	createToolbar: function(){
		webix.ui({
			view:"toolbar",
			id:"toolbar",
			paddingY:1,
			height:40,
			css:"toolbar-bottom",
			cols: [
				{
					view: "button",
					id: "start_button",
					css:"webix_transparent",
					type: "image",
					image: "/img/start.png",
					width: 40,
					on: {
						onItemClick: function () {
							// 点击win图标，显示菜单，再次就隐藏
							if ($$("winmenu").config.hidden === false){
								$$("winmenu").hide();
							}else{
								$$("winmenu").show();
							}
						}
					}
				},
				{},
				//一个在左一个在右，中间隔出空白，右下角是时间框
				{ view:"template", id:"time", width:95, css:"time-template" }
			]
		});
	},
	// 全屏操作
	fullScreen: function(mode){
		var el = mode? document.documentElement:document,
			rfs;
		if(mode){
			rfs = (
				el.requestFullScreen ||
				el.webkitRequestFullScreen||
				el.mozRequestFullScreen||
				el.msRequestFullScreen
			);
		}
		else{
			rfs = (
				el.cancelFullScreen ||
				el.webkitExitFullscreen ||
				el.mozCancelFullScreen ||
				el.msExitFullscreen
			);
		}

		if(rfs){
			rfs.call(el);
			return true;
		}
		return false;
	},
	// 点击底部工具栏左侧图标，展示菜单。此处就是建立菜单栏
	createMenu: function(){
		webix.require("/js/views/winmenu.js");
		webix.require("/js/views/winmenu.css", function(){
			webix.ui({
				view:"popup",
				id:"winmenu",
				hidden:true,
				css:"winmenu",
				body: {
					view:"layout",
					height:470,
					width:1000,
					id:"lay",
					cols:[
						{
							view:"layout",
							rows:[
								{
									//登录者界面
									// view:"template",
									view: "list",
									height:40,
									width:240,
									css:"start-menu-list",
									select:true,
									template: "<div class='desktop-icons start-menu-item'><div class='start-menu-item-image-bg'><img class='start-menu-item-image' src='#image#'></div><div class='start-menu-item-image-title'>#value#</div></div>",
									data:[
										{id: "person set", value: JSON.parse(JSON.parse(localStorage.getItem('access_user'))).name+"&nbsp&nbsp&nbsp个人设置", image:"/img/userphoto.png"}
									]
								},
								{
									view:"label",
									css:"start-menu-title",
									label: "应用"
								},
								{
									//同桌面应用的一个表单
									view:"list",
									height:320,
									width:240,
									css:"start-menu-list",
									template:"<div class='desktop-icons start-menu-item'><div class='start-menu-item-image-bg'><img class='start-menu-item-image' src='/static#image#' ></div><div class='start-menu-item-image-title'>#title#</div></div>",
									type:{
										height:40
									},
									select:true,
									data:webix.copy(startmenu_icons),
									on:{
										//单击执行功能
										onItemClick: function(id){
											if(id == "a_UDA"){
												window.location.href = "http://202.127.204.41:8080/udaclient/"
											}
											else if(id =="a_EngineeringData"){
												window.location.href = "http://202.127.204.30"
											}
											else {
												desktopApp.wins.showApp(id)
											}
											$$("winmenu").hide();
										}
									}
								},
								{
									//全屏和signout两个图表
									view:"list",
									width:240,
									id: "winmenu-options-list",
									css:"start-menu-list icon",
									template: function(obj){
										var icon = "image",
											value = "value";
										if(	obj.state){
											icon += obj.state;
											value += obj.state;
										}
										return "<div class='menu-sys-icon' style='background-image:url("+obj[icon]+")'></div>"+obj[value];
									},
									type:{
										height:30
									},
									select:true,
									data:[
										{id: "full-screen", value: "Full screen", value1: "Exit full screen", image:"/img/fullscreen.png", image1:"/img/fullscreen-exit.png", state:0},
										{id: "sign-out", value: "Sign out", image:"/img/signout.png"}
									],
									on:{
										onItemClick: function(id){
											$$("winmenu").hide();

											if(id == "sign-out"){
												desktopApp.signOut();
											}
											else if(id == "full-screen"){
												var item = this.getItem(id);
												if(desktopApp.fullScreen(!item.state)){
													item.state = item.state?0:1;
													this.refresh(id);
												}
											}
										}
									}
								}
							]
						},
						//展示额外菜单，目前不需要，直接注释，后续需要在解除
						// {
						// 	view:"layout",
						// 	rows:[
						// 		{
						// 			view:"label",
						// 			css:"start-image-menu-title",
						// 			label: "Life at a glance",
						// 			height:60
						// 		},
						// 		{
						// 			view:"winmenu",
						// 			borderless:true,
						// 			data:winmenu_1,
						// 			width:315, height:315,
						// 			xCount:3, yCount:3,
						// 			on:{
						// 				onItemClick: function(id){
						// 					desktopApp.wins.showEmptyApp(this.getItem(id));
						// 				}
						// 			}
						// 		}
						// 	]
						// },
						// {width:17},
						// {
						// 	view:"layout",
						// 	rows:[
						// 		{
						// 			view:"label",
						// 			css:"start-image-menu-title",
						// 			label: "Play and Explore",
						// 			height:60
						// 		},
						// 		{
						// 			view:"winmenu",
						// 			borderless:true,
						// 			data:winmenu_2,
						// 			width:315, height:315,
						// 			xCount:3, yCount:3,
						// 			on:{
						// 				onItemClick: function(id){
						// 					desktopApp.wins.showEmptyApp(this.getItem(id));
						// 				}
						// 			}
						// 		}
						// 	]
						// }
					]
				},
				// // 将菜单栏定位到底部工具栏上方
				position:function(state){
					state.left = 0;
					// state.top = document.documentElement.clientHeight;
					state.top = 40;

				}
			});
		});
	},
	//右下角更新时间的代码 update+start
	updateTime: function(){
		var tm=new Date();
		var h=tm.getHours();
		var m= webix.Date.toFixed(tm.getMinutes());
		var s= webix.Date.toFixed(tm.getSeconds());
		var day = tm.getDate();
		var month = tm.getMonth()+1;
		var year = tm.getFullYear();
		var time = +h+":"+m+":"+s;
		var date = year+"/"+month+"/"+day;
		$$("time").setHTML("<div class='toolbar-time'>"+date+"</div><div class='toolbar-time'>"+time+"</div>");
	},
	startTime: function(){
		setInterval(this.updateTime, 100 );
	},
	//移除之前的组件中css结构
	deleteActiveBg: function(){
		var views = $$("toolbar").getChildViews();
		
		for(var i=0; i < views.length; i++) {
			var id = views[i].config.id;
			webix.html.removeCss($$(id).$view, "active");
		}
	},
	// 增加效果
	setActiveWindow: function(id){
		desktopApp.wins.setActiveStyle(id);
		var btn = $$(id.replace("win","button"));
		if(btn){
			desktopApp.deleteActiveBg();
			webix.html.addCss(btn.$view, "active");
		}
	},
	// show toolbar button for a window。windows界面上的图标
	beforeWinShow: function(name){
		var id = (typeof name == "object"?(name.id+"_button"):(name+"_button"));
		var winId = (typeof name == "object"?(name.id+"_win"):(name+"_win"));
		//获取类型
		var btn = $$(id);
		if( btn == webix.undefined){
			var template = "";
			// 找对应名字的css和js，原有的已经删除，此处可以重写js文件，换成需要的界面。
			if(typeof name == "object"){
				if(name.img){
					//该名字对应的字段有img元素，data中有设置图片，此处会插入图片
					template = "<div class='"+name.$css+"'><img class='"+name.$css+"' src='/img/"+name+".png"+"></div>";
				}
				else if(name.icon){
					//已有图标没有走这个线路，应该是没有标签
					template = "<div class='"+name.$css+"'><span class='mdi mdi-"+name.icon+"'></span></div>";
				}
			}
			else{
				// template = "<img class='app_icon' src='/img/"+name+".png"+"'>";
				// template = "<div class='"+name.$css+"'><img class='"+name.$css+"' src='/"+name+".png"+"></div>";
				template = "<img class='app_icon' src='/img/"+name+".png"+"'>";
			}

			webix.ui({
				view:"button",
				//修饰上面的图片和名字变成一个button
				//底层工具栏上的图标
				id: id,
				css:"toolbar-icon",
				type:"htmlbutton",
				label: template,
				width:40,
				popup:"chilmenu",
				on:{
					onItemClick:function(){

						$$(winId).show();
						desktopApp.deleteActiveBg();
						webix.html.addCss(btn.$view, "active");
					}
				}
			});
			webix.ui({
				view:"popup",
				id:"chilmenu",
				width:100,
				body:{
					view:"list",
					data:[
						{id:"open",name:"显示"},
						{
							id:"close",
							name:"关闭",
							Click:function () {
								$$(id).close();
								webix.html.removeCss($$(winId).$view, "active");
							}
						},
					],
					template:"#name#",
					autoheight:true,
					select:true
				},
			});
			btn = $$(id);
			$$("toolbar").addView(btn,this.buttonCount);
			desktopApp.deleteActiveBg();
			webix.html.addCss(btn.$view, "active");
			this.buttonCount++;
		}
		else {
			desktopApp.deleteActiveBg();
			webix.html.addCss(btn.$view, "active");
		}
	}
};