var desktop_icons = [
	{ id:"a_logbook", title:"Logbook", image:"../img/a_logbook.png", win:"a_logbook_win"},
	{ id:"a_EngineeringData", title:"Engineering Data", image:"../img/a_EngineeringData.png", win:"a_EngineeringData_win"},
	{ id:"a_UDA", title:"UDAClient", image:"../img/a_UDA.png", win:"a_UDA_win"},
	{ id:"a_MetaData", title:"Meta Data", image:"../img/a_MetaData.png", win:"a_MetaData_win"},
	{ id:"a_EastVideo", title:" East Video", image:"../img/a_EastVideo.png", win:"a_EastVideo_win"},
	// { id:"b_NoMachine", title:"NoMachine", image:"../static/img/b_NoMachine.png", win:"b_NoMachine_win"},
	// { id:"b_Xshell", title:"Xshell", image:"../static/img/b_Xshell.png", win:"b_Xshell_win"},

];


var startmenu_icons = [
	{ id:"a_logbook", title:"Logbook", image:"../img/a_logbook.png", win:"a_logbook_win"},
	{ id:"a_EngineeringData", title:"Engineering Data", image:"../img/a_EngineeringData.png", win:"a_EngineeringData_win"},
	{ id:"a_UDA", title:"UDAClient", image:"../img/a_UDA.png", win:"a_UDA_win"},
	{ id:"a_MetaData", title:"Meta Data", image:"../img/a_MetaData.png", win:"a_MetaData_win"},
	{ id:"a_EastVideo", title:" East Video", image:"../img/a_EastVideo.png", win:"a_EastVideo_win"},
	// { id:"b_NoMachine", title:"NoMachine", image:"../static/img/b_NoMachine.png", win:"b_NoMachine_win"},
	// { id:"b_Xshell", title:"Xshell", image:"../static/img/b_Xshell.png", win:"b_Xshell_win"},

];

var start_menu = { id:"1",value:"Start", submenu:[
	"Logbook",
	"UDAClient",
	"Engineering Data",
	"East Video",
	"Meta Data",

]};

var tasks =  {
	data:[
		{id:1, text:"Project #1", start_date:"01-11-2015", duration:9,order:10,
			progress:0.4, open:true},
		{id:"1.1", text:"Task #1.1", 	  start_date:"02-11-2015", duration:2, order:10,
			progress:0.6, parent:1},
		{id:"1.2", text:"Task #1.2",    start_date:"05-11-2015", duration:3, order:20,
			progress:0.6, parent:1},
		{id:"1.3", text:"Task #1.3",    start_date:"07-11-2015", duration:3, order:20,
			progress:0.2, parent:1},
		{id:2, text:"Project #2", start_date:"02-11-2015", duration:9,order:10,
			progress:0.4, open:true},
		{id:"2.1", text:"Task #2.1", 	  start_date:"03-11-2015", duration:3, order:10,
			progress:0.5, parent:2},
		{id:"2.2", text:"Task #2.2",    start_date:"06-11-2015", duration:5, order:20,
			progress:0.2, parent:2},
		{id:3, text:"Project #3", start_date:"11-11-2015", duration:10,order:10,
			progress:0, open:true},
		{id:"3.1", text:"Task #3.1", 	  start_date:"12-11-2015", duration:2, order:10,
			progress:0.6, parent:3},
		{id:"3.2", text:"Task #3.2",    start_date:"15-11-2015", duration:5, order:20,
			progress:0.6, parent:3}
	],
	links:[
		{ id:1, source:1, target:"1.1", type:"1"},
		{ id:2, source:"1.1", target:"1.2", type:"0"},
		{ id:4, source:2, target:"2.1", type:"1"},
		{ id:5, source:"2.1", target:"2.2", type:"0"},
		{ id:6, source:3, target:"3.1", type:"1"},
		{ id:7, source:"3.1", target:"3.2", type:"0"},
		{ id:8, source:"3.2", target:"3.3", type:"1"}
	]
};


var test_data_set_2015 = "<data><event id='1261150506' start_date='2015-08-01 18:00' end_date='2015-08-03 18:00' text='Sister Act' details='Palladium' /><event id='1261150507' start_date='2015-08-02 07:00' end_date='2015-08-02 09:00' text='Cat On a Hot Tin Roof' details='Novello Theatre' /><event id='1261150508' start_date='2015-08-02 07:00' end_date='2015-08-02 09:00' text='Grease' details='Piccadilly Theatre' /><event id='1261150509' start_date='2015-08-03 17:00' end_date='2015-08-03 19:00' text='Ladbrokes.com World Darts Championships' details='Alexandra Palace' /><event id='1261150510' start_date='2015-08-05 14:00' end_date='2015-08-05 16:00' text='Calendar Girls' details='Noel Coward Theatre' /><event id='1261150511' start_date='2015-08-06 08:00' end_date='2015-08-08 08:00' text='Dirty Dancing' details='Aldwych Theatre' /><event id='1261150512' start_date='2015-08-07 15:00' end_date='2015-08-07 17:00' text='Cirque du Soleil Varekai' details='Royal Albert Hall' /><event id='1261150513' start_date='2015-08-08 15:00' end_date='2015-08-08 17:00' text='Grease' details='Piccadilly Theatre' /><event id='1261150514' start_date='2015-08-09 09:00' end_date='2015-08-09 11:00' text='The Lion King' details='Lyceum Theatre' /><event id='1261150515' start_date='2015-08-09 07:00' end_date='2015-08-09 09:00' text='Cirque du Soleil Varekai' details='Royal Albert Hall' /><event id='1261150516' start_date='2015-08-10 10:00' end_date='2015-08-12 10:00' text='Cirque du Soleil Varekai' details='Royal Albert Hall' /><event id='1261150517' start_date='2015-08-12 09:00' end_date='2015-08-12 11:00' text='Masters Snooker 2015      Afternoon session' details='Wembley Arena' /></data>";