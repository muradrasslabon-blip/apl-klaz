package org.prebid.mobile.rendering.utils.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.view.WindowManager;
import org.prebid.mobile.LogUtil;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class OrientationBroadcastReceiver extends BroadcastReceiver {
    public Context a;
    public int b = -1;
    public boolean c;

    public void a(int i) {
        LogUtil.e(3, "OrientationBroadcastReceiver", "handleOrientationChange currentRotation = " + i);
    }

    public final void b(boolean z) {
        LogUtil.e(3, "OrientationBroadcastReceiver", "setOrientationChanged: " + z);
        this.c = z;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        LogUtil.e(3, "OrientationBroadcastReceiver", "onReceive");
        if ("android.intent.action.CONFIGURATION_CHANGED".equals(intent.getAction())) {
            int rotation = ((WindowManager) this.a.getSystemService("window")).getDefaultDisplay().getRotation();
            if (rotation == this.b) {
                b(false);
                return;
            }
            this.b = rotation;
            b(true);
            a(this.b);
        }
    }
}
