package ebk.ui.vip.vm;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends s {
    public final String a;
    public final ebk.data.entities.models.ad.s0 b;

    public c(String str, ebk.data.entities.models.ad.s0 s0Var) {
        str.getClass();
        s0Var.getClass();
        this.a = str;
        this.b = s0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.n.d(this.a, cVar.a) && this.b == cVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CloseEventAfterAdDeleted(adId=" + this.a + ", adStatus=" + this.b + ")";
    }
}
