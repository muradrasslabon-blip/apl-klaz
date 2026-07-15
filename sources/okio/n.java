package okio;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n extends h0 {
    public h0 e;

    public n(h0 h0Var) {
        h0Var.getClass();
        this.e = h0Var;
    }

    @Override // okio.h0
    public final h0 a() {
        return this.e.a();
    }

    @Override // okio.h0
    public final h0 b() {
        return this.e.b();
    }

    @Override // okio.h0
    public final long c() {
        return this.e.c();
    }

    @Override // okio.h0
    public final h0 d(long j) {
        return this.e.d(j);
    }

    @Override // okio.h0
    public final boolean e() {
        return this.e.e();
    }

    @Override // okio.h0
    public final void f() throws InterruptedIOException {
        this.e.f();
    }

    @Override // okio.h0
    public final h0 g(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.e.g(j, timeUnit);
    }
}
