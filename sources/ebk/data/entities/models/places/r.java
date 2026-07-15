package ebk.data.entities.models.places;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class r {
    public static final q Companion = new q();
    public final x a;

    public /* synthetic */ r(int i, x xVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = xVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && kotlin.jvm.internal.n.d(this.a, ((r) obj).a);
    }

    public final int hashCode() {
        x xVar = this.a;
        if (xVar == null) {
            return 0;
        }
        return xVar.hashCode();
    }

    public final String toString() {
        return "ResolveAddressApiResponse(data=" + this.a + ")";
    }
}
