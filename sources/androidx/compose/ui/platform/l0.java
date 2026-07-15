package androidx.compose.ui.platform;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class l0 implements ComponentCallbacks2 {
    public final /* synthetic */ androidx.compose.ui.res.d a;

    public l0(androidx.compose.ui.res.d dVar) {
        this.a = dVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        androidx.compose.ui.res.d dVar = this.a;
        synchronized (dVar) {
            dVar.a.c();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        androidx.compose.ui.res.d dVar = this.a;
        synchronized (dVar) {
            dVar.a.c();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        androidx.compose.ui.res.d dVar = this.a;
        synchronized (dVar) {
            dVar.a.c();
        }
    }
}
