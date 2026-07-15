package ebk.ui.post_ad.util;

import ebk.data.entities.models.ad.j7;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g {
    public final j7 a;
    public final h b;

    public g(j7 j7Var, h hVar) {
        j7Var.getClass();
        hVar.getClass();
        this.a = j7Var;
        this.b = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.n.d(this.a, gVar.a) && this.b == gVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SyncingImage(image=" + this.a + ", status=" + this.b + ")";
    }
}
