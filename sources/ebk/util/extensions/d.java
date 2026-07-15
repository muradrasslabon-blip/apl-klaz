package ebk.util.extensions;

import kotlin.jvm.internal.j0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements kotlinx.coroutines.flow.i {
    public final /* synthetic */ int a;
    public final /* synthetic */ kotlinx.coroutines.flow.i b;
    public final /* synthetic */ j0 c;

    public /* synthetic */ d(kotlinx.coroutines.flow.i iVar, j0 j0Var, int i) {
        this.a = i;
        this.b = iVar;
        this.c = j0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0061  */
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
            kotlinx.coroutines.flow.i r2 = r9.b
            r3 = 0
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = 1
            switch(r0) {
                case 0: goto L50;
                default: goto Lf;
            }
        Lf:
            boolean r0 = r11 instanceof kotlinx.coroutines.flow.a0
            if (r0 == 0) goto L20
            r0 = r11
            kotlinx.coroutines.flow.a0 r0 = (kotlinx.coroutines.flow.a0) r0
            int r7 = r0.m
            r8 = r7 & r5
            if (r8 == 0) goto L20
            int r7 = r7 - r5
            r0.m = r7
            goto L25
        L20:
            kotlinx.coroutines.flow.a0 r0 = new kotlinx.coroutines.flow.a0
            r0.<init>(r9, r11)
        L25:
            java.lang.Object r11 = r0.k
            kotlin.coroutines.intrinsics.a r5 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r7 = r0.m
            if (r7 == 0) goto L3c
            if (r7 != r6) goto L37
            ebk.util.extensions.d r9 = r0.j
            kotlin.p.n(r11)     // Catch: java.lang.Throwable -> L35
            goto L4a
        L35:
            r10 = move-exception
            goto L4b
        L37:
            com.braze.l1.a(r4)
            r1 = r3
            goto L4a
        L3c:
            kotlin.p.n(r11)
            r0.j = r9     // Catch: java.lang.Throwable -> L35
            r0.m = r6     // Catch: java.lang.Throwable -> L35
            java.lang.Object r9 = r2.emit(r10, r0)     // Catch: java.lang.Throwable -> L35
            if (r9 != r5) goto L4a
            r1 = r5
        L4a:
            return r1
        L4b:
            kotlin.jvm.internal.j0 r9 = r9.c
            r9.a = r10
            throw r10
        L50:
            boolean r0 = r11 instanceof ebk.util.extensions.c
            if (r0 == 0) goto L61
            r0 = r11
            ebk.util.extensions.c r0 = (ebk.util.extensions.c) r0
            int r7 = r0.m
            r8 = r7 & r5
            if (r8 == 0) goto L61
            int r7 = r7 - r5
            r0.m = r7
            goto L66
        L61:
            ebk.util.extensions.c r0 = new ebk.util.extensions.c
            r0.<init>(r9, r11)
        L66:
            java.lang.Object r11 = r0.k
            kotlin.coroutines.intrinsics.a r5 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r7 = r0.m
            kotlin.jvm.internal.j0 r9 = r9.c
            if (r7 == 0) goto L7d
            if (r7 != r6) goto L78
            java.lang.Object r10 = r0.j
            kotlin.p.n(r11)
            goto L93
        L78:
            com.braze.l1.a(r4)
            r1 = r3
            goto L95
        L7d:
            kotlin.p.n(r11)
            kotlin.m r11 = new kotlin.m
            java.lang.Object r3 = r9.a
            r11.<init>(r3, r10)
            r0.j = r10
            r0.m = r6
            java.lang.Object r11 = r2.emit(r11, r0)
            if (r11 != r5) goto L93
            r1 = r5
            goto L95
        L93:
            r9.a = r10
        L95:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.util.extensions.d.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
