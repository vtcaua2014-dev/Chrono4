package com.robsuu.chrono;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Toast;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends Activity {
    private static final int REQUEST_CODE_OVERLAY_PERMISSION = 1;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        checkPermission();
    }

    private void checkPermission() {
        if (hasOverlayPermission()) {
            startFloatingTimerService();
            finish();
        } else {
            requestOverlayPermission();
        }
    }

    private boolean hasOverlayPermission() {
        if (Build.VERSION.SDK_INT >= 23) {
            return Settings.canDrawOverlays(this);
        }
        return true;
    }

    private void requestOverlayPermission() {
        startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + getPackageName())), 1);
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            if (hasOverlayPermission()) {
                startFloatingTimerService();
                finish();
            } else {
                Toast.makeText(this, "Permission not granted. Please enable overlay permission.", 1).show();
                finish();
            }
        }
    }

    private void startFloatingTimerService() {
        startService(new Intent(this, (Class<?>) FloatingTimerService.class));
    }
}
