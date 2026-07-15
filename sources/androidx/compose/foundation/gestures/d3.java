package androidx.compose.foundation.gestures;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d3 implements androidx.compose.ui.input.nestedscroll.a {
    public final p3 a;
    public boolean b;

    public d3(p3 p3Var, boolean z) {
        this.a = p3Var;
        this.b = z;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long V(int i, long j, long j2) {
        if (!this.b) {
            return 0L;
        }
        p3 p3Var = this.a;
        if (p3Var.a.a()) {
            return 0L;
        }
        return p3Var.h(p3Var.d(p3Var.a.e(p3Var.d(p3Var.g(j2)))));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.ui.input.nestedscroll.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object p(long r5, long r7, kotlin.coroutines.Continuation r9) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r5 = r9 instanceof androidx.compose.foundation.gestures.c3
            if (r5 == 0) goto L13
            r5 = r9
            androidx.compose.foundation.gestures.c3 r5 = (androidx.compose.foundation.gestures.c3) r5
            int r6 = r5.m
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r6 & r0
            if (r1 == 0) goto L13
            int r6 = r6 - r0
            r5.m = r6
            goto L1a
        L13:
            androidx.compose.foundation.gestures.c3 r5 = new androidx.compose.foundation.gestures.c3
            kotlin.coroutines.jvm.internal.c r9 = (kotlin.coroutines.jvm.internal.c) r9
            r5.<init>(r4, r9)
        L1a:
            java.lang.Object r6 = r5.k
            kotlin.coroutines.intrinsics.a r9 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r0 = r5.m
            r1 = 1
            if (r0 == 0) goto L32
            if (r0 != r1) goto L2b
            long r7 = r5.j
            kotlin.p.n(r6)
            goto L4d
        L2b:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r4)
            r4 = 0
            return r4
        L32:
            kotlin.p.n(r6)
            boolean r6 = r4.b
            r2 = 0
            if (r6 == 0) goto L55
            androidx.compose.foundation.gestures.p3 r4 = r4.a
            boolean r6 = r4.i
            if (r6 == 0) goto L42
            goto L51
        L42:
            r5.j = r7
            r5.m = r1
            java.lang.Object r6 = r4.a(r7, r5)
            if (r6 != r9) goto L4d
            return r9
        L4d:
            androidx.compose.ui.unit.q r6 = (androidx.compose.ui.unit.q) r6
            long r2 = r6.a
        L51:
            long r2 = androidx.compose.ui.unit.q.d(r7, r2)
        L55:
            androidx.compose.ui.unit.q r4 = new androidx.compose.ui.unit.q
            r4.<init>(r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.d3.p(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
