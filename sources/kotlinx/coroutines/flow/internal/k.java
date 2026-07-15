package kotlinx.coroutines.flow.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements kotlinx.coroutines.flow.i {
    public final /* synthetic */ kotlinx.coroutines.channels.i a;
    public final /* synthetic */ int b;

    public k(kotlinx.coroutines.channels.i iVar, int i) {
        this.a = iVar;
        this.b = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        if (kotlinx.coroutines.f0.l(r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.internal.j
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.flow.internal.j r0 = (kotlinx.coroutines.flow.internal.j) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.internal.j r0 = new kotlinx.coroutines.flow.internal.j
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.j
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2a
            kotlin.p.n(r7)
            goto L53
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r5)
            r5 = 0
            return r5
        L31:
            kotlin.p.n(r7)
            goto L4a
        L35:
            kotlin.p.n(r7)
            kotlin.collections.j0 r7 = new kotlin.collections.j0
            int r2 = r5.b
            r7.<init>(r2, r6)
            r0.l = r4
            kotlinx.coroutines.channels.i r5 = r5.a
            java.lang.Object r5 = r5.n(r7, r0)
            if (r5 != r1) goto L4a
            goto L52
        L4a:
            r0.l = r3
            java.lang.Object r5 = kotlinx.coroutines.f0.l(r0)
            if (r5 != r1) goto L53
        L52:
            return r1
        L53:
            kotlin.c0 r5 = kotlin.c0.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.k.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
