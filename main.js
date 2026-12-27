const {app,BrowserWindow,Menu}=require('electron');
for(const s of ['force_high_performance_gpu','ignore-gpu-blocklist','enable-gpu-rasterization','disable-renderer-backgrounding','disable-background-timer-throttling','disable-frame-rate-limit','disable-gpu-vsync'])app.commandLine.appendSwitch(s);
app.whenReady().then(()=>{Menu.setApplicationMenu(null);
const w=new BrowserWindow({fullscreen:true,backgroundColor:'#000',webPreferences:{devTools:false,backgroundThrottling:false}});
w.loadFile('index.html');
w.webContents.on('before-input-event',(e,i)=>{if(i.key==='F11'&&i.type==='keyDown')w.setFullScreen(!w.isFullScreen())})});
app.on('window-all-closed',()=>app.quit());
