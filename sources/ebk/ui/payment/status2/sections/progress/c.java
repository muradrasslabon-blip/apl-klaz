package ebk.ui.payment.status2.sections.progress;

import ebk.data.entities.models.payment.r6;
import ebk.data.entities.models.payment.t6;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final t6 a;
    public final r6 b;

    public c(t6 t6Var, r6 r6Var) {
        t6Var.getClass();
        r6Var.getClass();
        this.a = t6Var;
        this.b = r6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && this.b == cVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Icon(type=" + this.a + ", color=" + this.b + ")";
    }
}
