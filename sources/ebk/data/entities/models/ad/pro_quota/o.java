package ebk.data.entities.models.ad.pro_quota;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class o {
    public static final n Companion = new n();
    public final f0 a;

    public /* synthetic */ o(int i, f0 f0Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = f0Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && kotlin.jvm.internal.n.d(this.a, ((o) obj).a);
    }

    public final int hashCode() {
        f0 f0Var = this.a;
        if (f0Var == null) {
            return 0;
        }
        return f0Var.hashCode();
    }

    public final String toString() {
        return "QuotaUsageAccounts(userAccount=" + this.a + ")";
    }
}
