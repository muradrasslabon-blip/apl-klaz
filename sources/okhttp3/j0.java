package okhttp3;

import java.io.Closeable;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j0 implements Closeable {
    public final d0 a;
    public final c0 b;
    public final String c;
    public final int d;
    public final r e;
    public final s f;
    public final m0 g;
    public final okio.e0 h;
    public final j0 i;
    public final j0 j;
    public final j0 k;
    public final long l;
    public final long m;
    public final androidx.sqlite.db.a n;
    public final q0 o;
    public g p;
    public final boolean q;

    public j0(d0 d0Var, c0 c0Var, String str, int i, r rVar, s sVar, m0 m0Var, okio.e0 e0Var, j0 j0Var, j0 j0Var2, j0 j0Var3, long j, long j2, androidx.sqlite.db.a aVar, q0 q0Var) {
        d0Var.getClass();
        c0Var.getClass();
        str.getClass();
        m0Var.getClass();
        q0Var.getClass();
        this.a = d0Var;
        this.b = c0Var;
        this.c = str;
        this.d = i;
        this.e = rVar;
        this.f = sVar;
        this.g = m0Var;
        this.h = e0Var;
        this.i = j0Var;
        this.j = j0Var2;
        this.k = j0Var3;
        this.l = j;
        this.m = j2;
        this.n = aVar;
        this.o = q0Var;
        boolean z = false;
        if (200 <= i && i < 300) {
            z = true;
        }
        this.q = z;
    }

    public final g a() {
        g gVar = this.p;
        if (gVar != null) {
            return gVar;
        }
        int i = g.n;
        g gVarM = kotlin.p.m(this.f);
        this.p = gVarM;
        return gVarM;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.g.close();
    }

    public final i0 d() {
        i0 i0Var = new i0();
        i0Var.c = -1;
        i0Var.g = m0.b;
        i0Var.o = q0.X0;
        i0Var.a = this.a;
        i0Var.b = this.b;
        i0Var.c = this.d;
        i0Var.d = this.c;
        i0Var.e = this.e;
        i0Var.f = this.f.g();
        i0Var.g = this.g;
        i0Var.h = this.h;
        i0Var.i = this.i;
        i0Var.j = this.j;
        i0Var.k = this.k;
        i0Var.l = this.l;
        i0Var.m = this.m;
        i0Var.n = this.n;
        i0Var.o = this.o;
        return i0Var;
    }

    public final l0 e() throws EOFException {
        m0 m0Var = this.g;
        okio.z zVarPeek = m0Var.N0().peek();
        okio.e eVar = new okio.e();
        zVarPeek.request(Long.MAX_VALUE);
        long jMin = Math.min(Long.MAX_VALUE, zVarPeek.b.b);
        while (jMin > 0) {
            long jI0 = zVarPeek.I0(eVar, jMin);
            if (jI0 == -1) {
                okhttp3.internal.f.b();
                return null;
            }
            jMin -= jI0;
        }
        l0 l0Var = m0.b;
        return new l0(m0Var.e(), eVar.b, eVar);
    }

    public final String toString() {
        return "Response{protocol=" + this.b + ", code=" + this.d + ", message=" + this.c + ", url=" + this.a.a + '}';
    }
}
