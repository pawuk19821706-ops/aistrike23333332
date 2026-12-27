package com.aistrike.two;
import android.app.Activity;
import android.os.Bundle;
import android.view.*;
import android.webkit.*;
public class MainActivity extends Activity {
  WebView w;
  @Override protected void onCreate(Bundle b){
    super.onCreate(b);
    getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
    Display.Mode best=getWindowManager().getDefaultDisplay().getMode(), cur=best;
    for(Display.Mode m:getWindowManager().getDefaultDisplay().getSupportedModes())
      if(m.getPhysicalWidth()==cur.getPhysicalWidth()&&m.getRefreshRate()>best.getRefreshRate())best=m;
    WindowManager.LayoutParams lp=getWindow().getAttributes();lp.preferredDisplayModeId=best.getModeId();getWindow().setAttributes(lp);
    w=new WebView(this);
    WebSettings s=w.getSettings();
    s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setMediaPlaybackRequiresUserGesture(false);
    w.setWebViewClient(new WebViewClient());w.setWebChromeClient(new WebChromeClient());
    setContentView(w);
    w.loadUrl("file:///android_asset/index.html");
  }
  @Override public void onWindowFocusChanged(boolean f){
    super.onWindowFocusChanged(f);
    if(f)getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY|View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION);
  }
  @Override protected void onPause(){super.onPause();w.onPause();}
  @Override protected void onResume(){super.onResume();w.onResume();}
}
