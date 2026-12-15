package de.marc.instagramclicker;

import android.app.Service;
import android.content.Intent;
import android.graphics.PixelFormat;
import android.os.Build;
import android.os.IBinder;
import android.provider.Settings;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;

public class OverlayService extends Service {
    private WindowManager wm; private LinearLayout panel;
    @Override public void onCreate() {
        super.onCreate();
        if (!Settings.canDrawOverlays(this)) { stopSelf(); return; }
        wm=(WindowManager)getSystemService(WINDOW_SERVICE);
        panel=new LinearLayout(this); panel.setOrientation(LinearLayout.VERTICAL);
        Button start=new Button(this); start.setText("START");
        start.setOnClickListener(v -> ClickerAccessibilityService.setRunning(true));
        Button stop=new Button(this); stop.setText("STOP");
        stop.setOnClickListener(v -> ClickerAccessibilityService.setRunning(false));
        Button close=new Button(this); close.setText("×");
        close.setOnClickListener(v -> stopSelf());
        panel.addView(start); panel.addView(stop); panel.addView(close);
        int type=Build.VERSION.SDK_INT>=26?WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY:WindowManager.LayoutParams.TYPE_PHONE;
        WindowManager.LayoutParams p=new WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT,
            type, WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE|WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT);
        p.gravity=Gravity.TOP|Gravity.RIGHT; p.x=20; p.y=180;
        wm.addView(panel,p);
    }
    @Override public void onDestroy(){ if(panel!=null) wm.removeView(panel); super.onDestroy(); }
    @Override public IBinder onBind(Intent i){ return null; }
}
