package androidx.camera.camera2.pipe;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {
    public final List a;

    public c0(List list) {
        this.a = list;
        a1 a1Var = (a1) kotlin.collections.e0.K(list);
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((a1) it.next()).b != a1Var.b) {
                com.braze.l1.a("All outputs must have the same format!");
                throw null;
            }
        }
    }

    public final String toString() {
        return androidx.appcompat.app.s.w(new StringBuilder("CameraStream.Config(outputs="), this.a, ", imageSourceConfig=null)");
    }
}
