if(window.desktopApp)window
	desktopApp.wins = {
		active: null,
		setActiveStyle: function(winId){
			if(desktopApp.wins.active)
				webix.html.removeCss($$(desktopApp.wins.active).$view,"active_win");
			webix.html.addCss($$(winId).$view,"active_win",true);
			desktopApp.wins.active = winId;
		},
		forEachWindow: function(func){
			var views = $$("toolbar").getChildViews();
			for(var i =1; i< views.length; i++){
				if(views[i].config.id.indexOf("_button") != -1){
					//win结尾展示窗口界面，button结尾展示工具栏图标
					var id = views[i].config.id.replace("button","win");
					if($$(id))
						func.call(this,id);
				}
			}
		},
		//隐藏全部界面
		hideAllWindows: function(){
			this.forEachWindow(function(id){
				if($$(id).isVisible()){
					$$(id).hide();
					 webix.html.removeCss($$(id.replace("_win","_button")).$view, "active");
				}
			});
		},
		//记录现在已打开的界面数量
		getVisibleWinCount: function(){
			var count = 0;
			this.forEachWindow(function(id){
				if($$(id).isVisible())
					count++;
			});
			return count;
		},
		getPosition: function(state){
			state.left = this.config.left;
			state.top = this.config.top;
			var width = this.config.width;
			var height = this.config.height;
			if(state.height + 40 >= state.maxHeight){
				state.height = state.maxHeight - 40;
			}
			if(this.config.fullscreen){
				if (!this.config.lastWindowPos)
				{
					this.config.lastWindowPos = { top: state.top, left: state.left, width:width,height:height };
				}
				state.top = 40;
				state.left = 0;
			}
			else{
				//第一次全屏后再点击全屏图标的结果
				if (this.config.lastWindowPos){
					
					var last = this.config.lastWindowPos;
					delete this.config.lastWindowPos;
					state.top = last.top+40;
					state.left = last.left;	
					state.width = last.width;
					state.height = last.height;
				}
				if(state.left+state.width > state.maxWidth){
					state.left -= state.left+state.width - state.maxWidth;
				}
				if(state.top+state.height +40 > state.maxHeight){
					state.top -= state.top+state.height +40 - state.maxHeight;
				}		
			}

		},
		//该函数暂时不需要
		showEmptyApp: function(obj){
			var winId = obj.id+"_win";
			if(!$$(winId)){
				var c = desktopApp.wins.getVisibleWinCount();

				webix.ui({
					view:"window",
					id: winId,
					css:"popup-window-custom "+obj.$css||"",
					// css:"popup-window-custom ",
					position: desktopApp.wins.getPosition,
					left: document.documentElement.clientWidth/2 - 400 + 15*c,
					top: document.documentElement.clientHeight/2 - 225 - 40 + 25*c,
					move:true,
					resize: true,
					toFront: true,
					height:450,
					width:800,
					head: this.ui.toolbar(
						obj.value+ " (Not implemented) ",
						function () {
							$$(winId).hide();
							webix.html.removeCss($$(obj.id+"_button").$view, "active");
						},function () {
							$$(winId).config.fullscreen = !$$(winId).config.fullscreen;
							$$(winId).resize();
							$$(winId).config.left = 0;
							$$(winId).config.top = 0;
						},function () {
							$$("toolbar").removeView(obj.id+"_button");
							$$(winId).hide();
							desktopApp.buttonCount--;
						}
					),
					body:{
						css: "empty-app",
						template: function(obj){
							var icon = "";
							if(obj.img){
								icon = "<img src='" + obj.img + "' align='center'>";
							}
							else if(obj.icon){
								icon = "<span class='webix_icon mdi mdi-" + obj.icon + "'></span>";
							}
							return "<div class='empty-app-inner' style='background-color:" + obj.color + ";'>" + icon + "</div>"
						},
						data: obj
					},
					on:{
						onBeforeShow: function(){
							desktopApp.beforeWinShow(obj);
						}
					}
				})
			}
			$$(winId).show();
			$$("winmenu").hide();
			desktopApp.wins.setActiveStyle(winId);
		},
		showApp: function(name){
			console.log(name);
			var winId = name+"_win";
			var c = desktopApp.wins.getVisibleWinCount();
			if(!$$(winId)){
				var config = desktopApp.wins.ui[name];
				webix.ui({
					view:"window",
					id: winId,
					// css:"popup-window-custom app "+config.css||"",
					css:"popup-window-custom app "+"",
					position: desktopApp.wins.getPosition,
					left: document.documentElement.clientWidth/2 - 400 + 10*c,
					top: document.documentElement.clientHeight/2 - 225 + 20*c,
					height:450,
					width:800,
					resize: true,
					move:true,
					toFront: true,
					head:  desktopApp.wins.ui.toolbar.apply(this,config.toolbar()),
					//待修改
					body: config.body(),
					on:config.events
				});

			}
			$$(winId).show();
			desktopApp.wins.setActiveStyle(winId);
		},
		ui:{
			toolbar: function(title, onHide, onMinMax, onClose ){
				return {
					view:"toolbar",
					height:23,
					css:"window-toolbar",
					margin:0,
					padding:0,
					cols:[
						{
							//显示子窗口
							view:"label",
							label: "<img src='/img/window-icon.png' class='header-window-icon'/> "+title
						},
						{
							//最小化最大化关闭
							view: "button",
							type: "image",
							image: "/img/hide_button.png",
							width:36,
							height:20,
							css:"hide-button webix_transparent",
							on:{
								onItemClick: onHide
							}
						},
						{
							view: "button",
							type: "image",
							image: "/img/resize_button.png",
							width:36,
							height:20,
							css:"resize-button webix_transparent",
							on: {
								onItemClick: onMinMax
							}
						},
						{
							view: "button",
							type: "image",
							image: "/img/close_button.png",
							width:36,
							height:20,
							css:"close-button webix_transparent",
							on: {
								onItemClick: onClose
							}
						}
					]
				};
			},
			a_logbook:{
				css:"no_border",
				toolbar: function(){
					return [
						"LogBook",
						//功能栏-最小化
						function () {
							$$('a_logbook_win').hide();
							webix.html.removeCss($$("a_logbook_button").$view, "active");
						},
						//功能栏-最大化
						function () {
							if($$("a_logbook_win").config.fullscreen){
								webix.fullscreen.exit();
								this.define({icon:"mdi mdi-fullscreen", tooltip:"Enable fullscreen mode"});
							}
							else{
								webix.fullscreen.set($$("a_logbook_win"));
								this.define({icon:"mdi mdi-fullscreen-exit", tooltip:"Disable fullscreen mode"});
							}
							this.refresh();
						},
						//功能栏-关闭
						function () {
							//管关闭键的
							$$("toolbar").removeView("a_logbook_button");
							$$('a_logbook_win').hide();
							desktopApp.buttonCount--; 
						},
					]
				},
				body: function(){
					return {
						//换链接
						view:"iframe",
						src:"/user/logbook",
					}
				},
				events:{
					onBeforeShow: function(){
						desktopApp.beforeWinShow("a_logbook");
					},
			},
		},
			a_EastVideo:{
				css:"no_border",
				toolbar: function(){
					return [
						"EastVideo",
						//功能栏-最小化
						function () {
							$$('a_EastVideo_win').hide();
							webix.html.removeCss($$("a_EastVideo_button").$view, "active");
						},
						//功能栏-最大化
						function () {
							if($$("a_EastVideo_win").config.fullscreen){
								webix.fullscreen.exit();
								this.define({icon:"mdi mdi-fullscreen", tooltip:"Enable fullscreen mode"});
							}
							else{
								webix.fullscreen.set($$("a_EastVideo_win"));
								this.define({icon:"mdi mdi-fullscreen-exit", tooltip:"Disable fullscreen mode"});
							}
							this.refresh();
						},
						//功能栏-关闭
						function () {
							//管关闭键的
							$$("toolbar").removeView("a_EastVideo_button");
							$$('a_EastVideo_win').hide();
							desktopApp.buttonCount--;
						},
					]
				},
				body: function(){
					return {
						view:"iframe",
						template:"aaa",
					}
				},
				events:{
					onBeforeShow: function(){
						desktopApp.beforeWinShow("a_EastVideo");
					},
				},
			},
			a_MetaData:{
				css:"no_border",
				toolbar: function(){
					return [
						"MetaData",
						//功能栏-最小化
						function () {
							$$('a_MetaData_win').hide();
							webix.html.removeCss($$("a_MetaData_button").$view, "active");
						},
						//功能栏-最大化
						function () {
							if($$("a_MetaData_win").config.fullscreen){
								webix.fullscreen.exit();
								this.define({icon:"mdi mdi-fullscreen", tooltip:"Enable fullscreen mode"});
							}
							else{
								webix.fullscreen.set($$("a_MetaData_win"));
								this.define({icon:"mdi mdi-fullscreen-exit", tooltip:"Disable fullscreen mode"});
							}
							this.refresh();
						},
						//功能栏-关闭
						function () {
							//管关闭键的
							$$("toolbar").removeView("a_MetaData_button");
							$$('a_MetaData_win').hide();
							desktopApp.buttonCount--;
						},
					]
				},
				body: function(){
					return {
						//更换连接
						view:"iframe",
						src:"http://localhost:10001/",
					}
				},
				events:{
					onBeforeShow: function(){
						desktopApp.beforeWinShow("a_MetaData");
					},
				},
			},
	},
}



