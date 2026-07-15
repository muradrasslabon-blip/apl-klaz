package kotlinx.coroutines.flow;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class v implements i {
    public final /* synthetic */ int a;
    public final /* synthetic */ kotlin.jvm.internal.f0 b;
    public final /* synthetic */ i c;

    public /* synthetic */ v(kotlin.jvm.internal.f0 f0Var, i iVar, int i) {
        this.a = i;
        this.b = f0Var;
        this.c = iVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(int r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.o1
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.flow.o1 r0 = (kotlinx.coroutines.flow.o1) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.o1 r0 = new kotlinx.coroutines.flow.o1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.j
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.l
            kotlin.c0 r3 = kotlin.c0.a
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L29
            kotlin.p.n(r7)
            return r3
        L29:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r5)
            r5 = 0
            return r5
        L30:
            kotlin.p.n(r7)
            if (r6 <= 0) goto L4a
            kotlin.jvm.internal.f0 r6 = r5.b
            boolean r7 = r6.a
            if (r7 != 0) goto L4a
            r6.a = r4
            kotlinx.coroutines.flow.k1 r6 = kotlinx.coroutines.flow.k1.START
            r0.l = r4
            kotlinx.coroutines.flow.i r5 = r5.c
            java.lang.Object r5 = r5.emit(r6, r0)
            if (r5 != r1) goto L4a
            return r1
        L4a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.v.a(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    @Override // kotlinx.coroutines.flow.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            int r0 = r4.a
            switch(r0) {
                case 0: goto L10;
                default: goto L5;
            }
        L5:
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            java.lang.Object r4 = r4.a(r5, r6)
            return r4
        L10:
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.u
            if (r0 == 0) goto L23
            r0 = r6
            kotlinx.coroutines.flow.u r0 = (kotlinx.coroutines.flow.u) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L23
            int r1 = r1 - r2
            r0.l = r1
            goto L28
        L23:
            kotlinx.coroutines.flow.u r0 = new kotlinx.coroutines.flow.u
            r0.<init>(r4, r6)
        L28:
            java.lang.Object r6 = r0.j
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L37
            kotlin.p.n(r6)
            goto L51
        L37:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r4)
            r1 = 0
            goto L53
        L3e:
            kotlin.p.n(r6)
            kotlin.jvm.internal.f0 r6 = r4.b
            r2 = 0
            r6.a = r2
            r0.l = r3
            kotlinx.coroutines.flow.i r4 = r4.c
            java.lang.Object r4 = r4.emit(r5, r0)
            if (r4 != r1) goto L51
            goto L53
        L51:
            kotlin.c0 r1 = kotlin.c0.a
        L53:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.v.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
