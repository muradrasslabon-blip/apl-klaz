package io.ktor.utils.io;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n0 implements t {
    public final t b;
    public final kotlinx.io.a c;
    public long d;
    public long e;

    public n0(t tVar) {
        tVar.getClass();
        this.b = tVar;
        this.c = new kotlinx.io.a();
    }

    @Override // io.ktor.utils.io.t
    public final void a(Throwable th) {
        this.b.a(th);
    }

    @Override // io.ktor.utils.io.t
    public final Throwable b() {
        return this.b.b();
    }

    public final void c() {
        d();
        this.d += this.c.p(this.b.g());
    }

    public final void d() {
        long j = this.e;
        long j2 = this.d;
        long j3 = this.c.c;
        this.e = (j2 - j3) + j;
        this.d = j3;
    }

    @Override // io.ktor.utils.io.t
    public final kotlinx.io.a g() {
        c();
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // io.ktor.utils.io.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(int r9, kotlin.coroutines.jvm.internal.c r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof io.ktor.utils.io.m0
            if (r0 == 0) goto L13
            r0 = r10
            io.ktor.utils.io.m0 r0 = (io.ktor.utils.io.m0) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            io.ktor.utils.io.m0 r0 = new io.ktor.utils.io.m0
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.j
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 1
            if (r2 == 0) goto L2e
            if (r2 != r3) goto L27
            kotlin.p.n(r10)
            goto L4b
        L27:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r8)
            r8 = 0
            return r8
        L2e:
            kotlin.p.n(r10)
            r8.c()
            kotlinx.io.a r10 = r8.c
            long r4 = r10.c
            long r6 = (long) r9
            int r10 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r10 < 0) goto L40
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            return r8
        L40:
            r0.l = r3
            io.ktor.utils.io.t r10 = r8.b
            java.lang.Object r10 = r10.h(r9, r0)
            if (r10 != r1) goto L4b
            return r1
        L4b:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r9 = r10.booleanValue()
            if (r9 == 0) goto L59
            r8.c()
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            return r8
        L59:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.n0.h(int, kotlin.coroutines.jvm.internal.c):java.lang.Object");
    }

    @Override // io.ktor.utils.io.t
    public final boolean i() {
        return this.c.e0() && this.b.i();
    }
}
