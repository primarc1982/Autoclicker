package de.marc.instagramclicker;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.graphics.Path;
import android.os.Handler;
import android.os.Looper;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.graphics.Rect;
import java.util.Locale;

public class ClickerAccessibilityService extends AccessibilityService {
    private static volatile boolean running=false;
    private final Handler h=new Handler(Looper.getMainLooper());
    private int likes=0;
    private long lastAction=0;
    private boolean actionPending=false;
    private static final int MAX_LIKES=80;
    private static final long INTERVAL=30_000L;

    public static void setRunning(boolean value){ running=value; }
    @Override public void onAccessibilityEvent(AccessibilityEvent e) {
        if (!running || actionPending || !isInstagramForeground()) return;
        if (likes>=MAX_LIKES) { running=false; return; }
        long wait=Math.max(0, INTERVAL-(System.currentTimeMillis()-lastAction));
        actionPending=true;
        h.postDelayed(() -> { actionPending=false; processFeed(); }, wait);
    }
    private boolean isInstagramForeground(){
        AccessibilityNodeInfo r=getRootInActiveWindow();
        if(r==null) return false;
        CharSequence pkg=r.getPackageName();
        return pkg!=null && "com.instagram.android".contentEquals(pkg);
    }
    private void processFeed(){
        if(!running || !isInstagramForeground()) return;
        AccessibilityNodeInfo root=getRootInActiveWindow();
        if(root==null) return;
        // Only act on a clearly labelled, currently unliked Like control.
        AccessibilityNodeInfo like=findLabel(root, new String[]{"like","gefällt mir"});
        AccessibilityNodeInfo unlike=findLabel(root, new String[]{"unlike","gefällt mir nicht mehr"});
        if(like!=null && unlike==null && like.isClickable()){
            like.performAction(AccessibilityNodeInfo.ACTION_CLICK);
            likes++; lastAction=System.currentTimeMillis();
            h.postDelayed(this::scrollFeed, 1800);
        } else {
            // No unambiguous Like control: do not guess or tap coordinates.
            h.postDelayed(this::scrollFeed, 1800);
        }
        root.recycle();
    }
    private AccessibilityNodeInfo findLabel(AccessibilityNodeInfo n, String[] labels){
        if(n==null) return null;
        CharSequence d=n.getContentDescription(), t=n.getText();
        String s=((d==null?"":d.toString())+" "+(t==null?"":t.toString())).toLowerCase(Locale.ROOT);
        for(String x:labels) if(s.contains(x)) return n;
        for(int i=0;i<n.getChildCount();i++){
            AccessibilityNodeInfo found=findLabel(n.getChild(i),labels);
            if(found!=null) return found;
        }
        return null;
    }
    private void scrollFeed(){
        if(!running || !isInstagramForeground()) return;
        AccessibilityNodeInfo root=getRootInActiveWindow();
        if(root==null) return;
        boolean scrolled=root.performAction(AccessibilityNodeInfo.ACTION_SCROLL_FORWARD);
        root.recycle();
        if(!scrolled){
            // Conservative swipe gesture if the accessibility tree exposes no scroll action.
            Path path=new Path(); path.moveTo(540,1500); path.lineTo(540,500);
            GestureDescription g=new GestureDescription.Builder()
                .addStroke(new GestureDescription.StrokeDescription(path,100,500)).build();
            dispatchGesture(g,null,null);
        }
        h.postDelayed(() -> { if(running) processFeed(); }, 2500);
    }
    @Override public void onInterrupt(){ running=false; }
    @Override public void onDestroy(){ running=false; h.removeCallbacksAndMessages(null); super.onDestroy(); }
}
