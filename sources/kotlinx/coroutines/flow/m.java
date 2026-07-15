package kotlinx.coroutines.flow;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m implements i {
    public final /* synthetic */ int a;
    public final /* synthetic */ kotlinx.coroutines.channels.v b;

    public /* synthetic */ m(kotlinx.coroutines.channels.v vVar, int i) {
        this.a = i;
        this.b = vVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    @Override // kotlinx.coroutines.flow.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            int r0 = r9.a
            kotlin.c0 r1 = kotlin.c0.a
            kotlinx.coroutines.channels.v r2 = r9.b
            r3 = 0
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = 1
            switch(r0) {
                case 0: goto L4d;
                default: goto Lf;
            }
        Lf:
            boolean r0 = r11 instanceof kotlinx.coroutines.flow.n
            if (r0 == 0) goto L20
            r0 = r11
            kotlinx.coroutines.flow.n r0 = (kotlinx.coroutines.flow.n) r0
            int r7 = r0.l
            r8 = r7 & r5
            if (r8 == 0) goto L20
            int r7 = r7 - r5
            r0.l = r7
            goto L25
        L20:
            kotlinx.coroutines.flow.n r0 = new kotlinx.coroutines.flow.n
            r0.<init>(r9, r11)
        L25:
            java.lang.Object r9 = r0.j
            kotlin.coroutines.intrinsics.a r11 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r5 = r0.l
            if (r5 == 0) goto L38
            if (r5 != r6) goto L33
            kotlin.p.n(r9)
            goto L4c
        L33:
            com.braze.l1.a(r4)
            r1 = r3
            goto L4c
        L38:
            kotlin.p.n(r9)
            if (r10 != 0) goto L3f
            com.auth0.android.util.a r10 = kotlinx.coroutines.flow.internal.b.b
        L3f:
            r0.l = r6
            kotlinx.coroutines.channels.u r2 = (kotlinx.coroutines.channels.u) r2
            kotlinx.coroutines.channels.i r9 = r2.f
            java.lang.Object r9 = r9.n(r10, r0)
            if (r9 != r11) goto L4c
            r1 = r11
        L4c:
            return r1
        L4d:
            boolean r0 = r11 instanceof kotlinx.coroutines.flow.l
            if (r0 == 0) goto L5e
            r0 = r11
            kotlinx.coroutines.flow.l r0 = (kotlinx.coroutines.flow.l) r0
            int r7 = r0.l
            r8 = r7 & r5
            if (r8 == 0) goto L5e
            int r7 = r7 - r5
            r0.l = r7
            goto L63
        L5e:
            kotlinx.coroutines.flow.l r0 = new kotlinx.coroutines.flow.l
            r0.<init>(r9, r11)
        L63:
            java.lang.Object r9 = r0.j
            kotlin.coroutines.intrinsics.a r11 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r5 = r0.l
            if (r5 == 0) goto L76
            if (r5 != r6) goto L71
            kotlin.p.n(r9)
            goto L8a
        L71:
            com.braze.l1.a(r4)
            r1 = r3
            goto L8a
        L76:
            kotlin.p.n(r9)
            if (r10 != 0) goto L7d
            com.auth0.android.util.a r10 = kotlinx.coroutines.flow.internal.b.b
        L7d:
            r0.l = r6
            kotlinx.coroutines.channels.u r2 = (kotlinx.coroutines.channels.u) r2
            kotlinx.coroutines.channels.i r9 = r2.f
            java.lang.Object r9 = r9.n(r10, r0)
            if (r9 != r11) goto L8a
            r1 = r11
        L8a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.m.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
