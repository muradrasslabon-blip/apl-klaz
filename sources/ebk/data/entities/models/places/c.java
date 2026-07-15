package ebk.data.entities.models.places;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class c {
    public static final b Companion = new b();
    public final f a;

    public /* synthetic */ c(int i, f fVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = fVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && kotlin.jvm.internal.n.d(this.a, ((c) obj).a);
    }

    public final int hashCode() {
        f fVar = this.a;
        if (fVar == null) {
            return 0;
        }
        return fVar.hashCode();
    }

    public final String toString() {
        return "AutocompleteApiResponse(data=" + this.a + ")";
    }
}
