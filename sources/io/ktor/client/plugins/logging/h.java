package io.ktor.client.plugins.logging;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlinx.coroutines.k1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(h.class, "requestLogged");
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(h.class, "responseLogged");
    public final m a;
    public final StringBuilder b = new StringBuilder();
    public final StringBuilder c = new StringBuilder();
    public final k1 d = kotlinx.coroutines.b0.d();
    public final k1 e = kotlinx.coroutines.b0.d();
    private volatile /* synthetic */ int requestLogged = 0;
    private volatile /* synthetic */ int responseLogged = 0;

    public h(m mVar) {
        this.a = mVar;
    }

    public final void a() {
        k1 k1Var = this.d;
        if (f.compareAndSet(this, 0, 1)) {
            try {
                String string = kotlin.text.x.o0(this.b).toString();
                if (string.length() > 0) {
                    this.a.q(string);
                }
            } finally {
                k1Var.s0();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(kotlin.coroutines.jvm.internal.c r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof io.ktor.client.plugins.logging.e
            if (r0 == 0) goto L13
            r0 = r6
            io.ktor.client.plugins.logging.e r0 = (io.ktor.client.plugins.logging.e) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            io.ktor.client.plugins.logging.e r0 = new io.ktor.client.plugins.logging.e
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.j
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.l
            kotlin.c0 r3 = kotlin.c0.a
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L29
            kotlin.p.n(r6)
            goto L48
        L29:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r5)
            r5 = 0
            return r5
        L30:
            kotlin.p.n(r6)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r6 = io.ktor.client.plugins.logging.h.g
            r2 = 0
            boolean r6 = r6.compareAndSet(r5, r2, r4)
            if (r6 != 0) goto L3d
            goto L5d
        L3d:
            r0.l = r4
            kotlinx.coroutines.k1 r6 = r5.d
            java.lang.Object r6 = r6.K(r0)
            if (r6 != r1) goto L48
            return r1
        L48:
            java.lang.StringBuilder r6 = r5.c
            java.lang.CharSequence r6 = kotlin.text.x.o0(r6)
            java.lang.String r6 = r6.toString()
            int r0 = r6.length()
            if (r0 <= 0) goto L5d
            io.ktor.client.plugins.logging.m r5 = r5.a
            r5.q(r6)
        L5d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.logging.h.b(kotlin.coroutines.jvm.internal.c):java.lang.Object");
    }

    public final void c(String str) {
        String string = kotlin.text.x.o0(str).toString();
        StringBuilder sb = this.b;
        sb.append(string);
        sb.append('\n');
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(java.lang.String r5, kotlin.coroutines.jvm.internal.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.ktor.client.plugins.logging.f
            if (r0 == 0) goto L13
            r0 = r6
            io.ktor.client.plugins.logging.f r0 = (io.ktor.client.plugins.logging.f) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            io.ktor.client.plugins.logging.f r0 = new io.ktor.client.plugins.logging.f
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.k
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            java.lang.String r5 = r0.j
            kotlin.p.n(r6)
            goto L40
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r4)
            r4 = 0
            return r4
        L30:
            kotlin.p.n(r6)
            r0.j = r5
            r0.m = r3
            kotlinx.coroutines.k1 r6 = r4.e
            java.lang.Object r6 = r6.K(r0)
            if (r6 != r1) goto L40
            return r1
        L40:
            java.lang.StringBuilder r4 = r4.c
            r4.append(r5)
            kotlin.c0 r4 = kotlin.c0.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.logging.h.d(java.lang.String, kotlin.coroutines.jvm.internal.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(java.lang.String r5, kotlin.coroutines.jvm.internal.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.ktor.client.plugins.logging.g
            if (r0 == 0) goto L13
            r0 = r6
            io.ktor.client.plugins.logging.g r0 = (io.ktor.client.plugins.logging.g) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            io.ktor.client.plugins.logging.g r0 = new io.ktor.client.plugins.logging.g
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.k
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            java.lang.String r5 = r0.j
            kotlin.p.n(r6)
            goto L40
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r4)
            r4 = 0
            return r4
        L30:
            kotlin.p.n(r6)
            r0.j = r5
            r0.m = r3
            kotlinx.coroutines.k1 r6 = r4.d
            java.lang.Object r6 = r6.K(r0)
            if (r6 != r1) goto L40
            return r1
        L40:
            java.lang.CharSequence r5 = kotlin.text.x.o0(r5)
            java.lang.String r5 = r5.toString()
            io.ktor.client.plugins.logging.m r4 = r4.a
            r4.q(r5)
            kotlin.c0 r4 = kotlin.c0.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.logging.h.e(java.lang.String, kotlin.coroutines.jvm.internal.c):java.lang.Object");
    }
}
