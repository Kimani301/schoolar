const {app,BrowserWindow,shell}=require('electron');
app.whenReady().then(()=>{const win=new BrowserWindow({width:1280,height:820,autoHideMenuBar:true,webPreferences:{plugins:true}});
win.webContents.setWindowOpenHandler(({url})=>{if(url.startsWith('https:')){shell.openExternal(url);return{action:'deny'}}return{action:'allow'}});
win.loadFile('www/index.html')});
app.on('window-all-closed',()=>app.quit());
