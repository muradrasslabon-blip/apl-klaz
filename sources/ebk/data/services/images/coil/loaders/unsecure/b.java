package ebk.data.services.images.coil.loaders.unsecure;

import kotlinx.coroutines.d2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final d2 a;

    public b(d2 d2Var) {
        this.a = d2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.a.equals(((b) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    public final String toString() {
        return "JobInfo(job=" + this.a + ", tag=null)";
    }
}
