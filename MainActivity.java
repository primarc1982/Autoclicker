package de.marc.instagramclicker;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private static final int OVERLAY_REQ = 41;
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL); l.setPadding(32,40,32,32);
        TextView title = new TextView(this);
        title.setText("INSTAGRAM AUTO CLICKER\n\nDer Clicker arbeitet nur im Instagram-Feed. Maximal 80 Likes pro Sitzung, mindestens 30 Sekunden Abstand. Bei Instagram-Warnungen sofort stoppen.");
        title.setTextSize(18); l.addView(title);
        Button overlay = new Button(this); overlay.setText("1 · Overlay-Berechtigung erteilen");
        overlay.setOnClickListener(v -> {
            if (!Settings.canDrawOverlays(this)) {
                Intent i = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:"+getPackageName()));
                startActivityForResult(i, OVERLAY_REQ);
            } else startOverlay();
        }); l.addView(overlay);
        Button accessibility = new Button(this); accessibility.setText("2 · Bedienungshilfe aktivieren");
        accessibility.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
        l.addView(accessibility);
        Button launch = new Button(this); launch.setText("3 · Instagram öffnen");
        launch.setOnClickListener(v -> {
            Intent i = getPackageManager().getLaunchIntentForPackage("com.instagram.android");
            if (i != null) startActivity(i);
            else title.setText("Instagram ist nicht installiert.");
            if (Settings.canDrawOverlays(this)) startOverlay();
        }); l.addView(launch);
        TextView note = new TextView(this);
        note.setText("\nBedienung: Im Overlay START drücken. STOP beendet die Automatik. Der Clicker prüft den Status, setzt höchstens 80 Likes und scrollt dann weiter. Er interagiert nicht mit Werbung, Reels oder Stories.");
        note.setTextSize(14); l.addView(note);
        setContentView(l);
    }
    private void startOverlay() { startService(new Intent(this, OverlayService.class)); }
}
