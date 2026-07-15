package androidx.browser.customtabs;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Bundle b;
    public final /* synthetic */ g c;

    public /* synthetic */ c(g gVar, Bundle bundle, int i) {
        this.a = i;
        this.c = gVar;
        this.b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Bundle bundle = this.b;
        g gVar = this.c;
        switch (i) {
            case 0:
                gVar.b.onMessageChannelReady(bundle);
                break;
            default:
                gVar.b.onMinimized(bundle);
                break;
        }
    }
}
