package androidx.constraintlayout.compose;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q {
    public final Object a;
    public final LinkedHashMap b = new LinkedHashMap();

    public q(Object obj) {
        this.a = obj;
    }

    public Object a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && kotlin.jvm.internal.n.d(a(), ((q) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }
}
