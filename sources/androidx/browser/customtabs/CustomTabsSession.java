package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class CustomTabsSession {
    public final Object a = new Object();
    public final android.support.customtabs.d b;
    public final g c;
    public final ComponentName d;
    public final PendingIntent e;

    public CustomTabsSession(android.support.customtabs.d dVar, g gVar, ComponentName componentName, PendingIntent pendingIntent) {
        this.b = dVar;
        this.c = gVar;
        this.d = componentName;
        this.e = pendingIntent;
    }

    public final void a(String str) {
        Bundle bundle = new Bundle();
        PendingIntent pendingIntent = this.e;
        if (pendingIntent != null) {
            bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
        }
        synchronized (this.a) {
            try {
                try {
                    ((android.support.customtabs.b) this.b).g(this.c, str, bundle);
                } catch (RemoteException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
