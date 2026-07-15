package coil3.network;

import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class q {
    public final int a;
    public final long b;
    public final long c;
    public final o d;
    public final r e;
    public final Object f;

    public q(int i, long j, long j2, o oVar, r rVar, Object obj) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = oVar;
        this.e = rVar;
        this.f = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.a == qVar.a && this.b == qVar.b && this.c == qVar.c && kotlin.jvm.internal.n.d(this.d, qVar.d) && kotlin.jvm.internal.n.d(this.e, qVar.e) && kotlin.jvm.internal.n.d(this.f, qVar.f);
    }

    public final int hashCode() {
        int iF = androidx.appcompat.app.s.f(g1.a(g1.a(this.a * 31, 31, this.b), 31, this.c), this.d.a, 31);
        r rVar = this.e;
        int iHashCode = (iF + (rVar == null ? 0 : rVar.a.hashCode())) * 31;
        Object obj = this.f;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NetworkResponse(code=");
        sb.append(this.a);
        sb.append(", requestMillis=");
        sb.append(this.b);
        androidx.compose.material.c.y(sb, ", responseMillis=", this.c, ", headers=");
        sb.append(this.d);
        sb.append(", body=");
        sb.append(this.e);
        sb.append(", delegate=");
        return g1.t(sb, this.f, ")");
    }
}
