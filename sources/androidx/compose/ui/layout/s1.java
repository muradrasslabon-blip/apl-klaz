package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s1 {
    public int a;
    public int b;
    public long c = 0;
    public long d = u1.a;
    public long e = 0;

    public abstract int Q(a aVar);

    public int T() {
        return (int) (this.c & 4294967295L);
    }

    public int U() {
        return (int) (this.c >> 32);
    }

    public final void V() {
        this.a = io.ktor.util.r.d((int) (this.c >> 32), androidx.compose.ui.unit.a.k(this.d), androidx.compose.ui.unit.a.i(this.d));
        int iD = io.ktor.util.r.d((int) (this.c & 4294967295L), androidx.compose.ui.unit.a.j(this.d), androidx.compose.ui.unit.a.h(this.d));
        this.b = iD;
        int i = this.a;
        long j = this.c;
        this.e = (((long) ((i - ((int) (j >> 32))) / 2)) << 32) | (4294967295L & ((long) ((iD - ((int) (j & 4294967295L))) / 2)));
    }

    public void a0(long j, float f, androidx.compose.ui.graphics.layer.b bVar) {
        d0(j, f, null);
    }

    public abstract void d0(long j, float f, Function1 function1);

    public final void e0(long j) {
        if (androidx.compose.ui.unit.l.a(this.c, j)) {
            return;
        }
        this.c = j;
        V();
    }

    public final void h0(long j) {
        if (androidx.compose.ui.unit.a.c(this.d, j)) {
            return;
        }
        this.d = j;
        V();
    }

    public Object k() {
        return null;
    }
}
