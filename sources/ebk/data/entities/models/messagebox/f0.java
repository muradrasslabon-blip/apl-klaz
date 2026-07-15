package ebk.data.entities.models.messagebox;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class f0 {
    public static final e0 Companion = new e0();
    public final c0 a;

    public /* synthetic */ f0(int i, c0 c0Var) {
        if ((i & 1) == 0) {
            this.a = new c0();
        } else {
            this.a = c0Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f0) && kotlin.jvm.internal.n.d(this.a, ((f0) obj).a);
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return "ConversationResponseLinks(next=" + this.a + ")";
    }

    public f0() {
        this.a = new c0();
    }
}
