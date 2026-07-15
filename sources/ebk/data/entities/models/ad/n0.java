package ebk.data.entities.models.ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class n0 {
    public static final j0 Companion = new j0();
    public final m0 a;

    public /* synthetic */ n0(int i, m0 m0Var) {
        if (1 == (i & 1)) {
            this.a = m0Var;
        } else {
            kotlinx.serialization.internal.z0.j(i, 1, i0.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n0) && kotlin.jvm.internal.n.d(this.a, ((n0) obj).a);
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return "AdResponse(value=" + this.a + ")";
    }
}
