package androidx.camera.camera2.pipe.compat;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m1 {
    public final Object a = new Object();
    public final LinkedHashMap b = new LinkedHashMap();

    public final void a(int i, String str, boolean z) {
        h4 h4Var;
        str.getClass();
        synchronized (this.a) {
            h4Var = (h4) this.b.get(new androidx.camera.camera2.pipe.r(str));
        }
        if (h4Var == null) {
            return;
        }
        h4Var.b.a(new androidx.camera.camera2.pipe.l0(i, z));
    }
}
