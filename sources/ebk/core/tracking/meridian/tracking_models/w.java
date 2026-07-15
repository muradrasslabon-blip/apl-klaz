package ebk.core.tracking.meridian.tracking_models;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class w {
    public final String a;
    public final ArrayList b;

    public w(String str, ArrayList arrayList) {
        this.a = str;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return kotlin.jvm.internal.n.d(this.a, wVar.a) && Double.compare(0.0d, 0.0d) == 0 && this.b.equals(wVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + androidx.compose.material.c.b((str == null ? 0 : str.hashCode()) * 31, 31, 0.0d);
    }

    public final String toString() {
        return "OrderTrackingData(id=" + this.a + ", netSum=0.0, articles=" + this.b + ")";
    }
}
