package androidx.browser.customtabs;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ g d;

    public /* synthetic */ b(g gVar, String str, Bundle bundle, int i) {
        this.a = i;
        this.d = gVar;
        this.b = str;
        this.c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Bundle bundle = this.c;
        String str = this.b;
        g gVar = this.d;
        switch (i) {
            case 0:
                gVar.b.extraCallback(str, bundle);
                break;
            default:
                gVar.b.onPostMessage(str, bundle);
                break;
        }
    }
}
