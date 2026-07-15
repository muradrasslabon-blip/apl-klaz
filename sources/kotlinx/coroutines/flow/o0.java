package kotlinx.coroutines.flow;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o0 implements i {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function2 b;
    public final /* synthetic */ kotlin.jvm.internal.j0 c;

    public /* synthetic */ o0(Function2 function2, kotlin.jvm.internal.j0 j0Var, int i) {
        this.a = i;
        this.b = function2;
        this.c = j0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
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
            kotlin.jvm.functions.Function2 r2 = r9.b
            r3 = 0
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = 1
            switch(r0) {
                case 0: goto L60;
                default: goto Lf;
            }
        Lf:
            boolean r0 = r11 instanceof kotlinx.coroutines.flow.r0
            if (r0 == 0) goto L20
            r0 = r11
            kotlinx.coroutines.flow.r0 r0 = (kotlinx.coroutines.flow.r0) r0
            int r7 = r0.l
            r8 = r7 & r5
            if (r8 == 0) goto L20
            int r7 = r7 - r5
            r0.l = r7
            goto L25
        L20:
            kotlinx.coroutines.flow.r0 r0 = new kotlinx.coroutines.flow.r0
            r0.<init>(r9, r11)
        L25:
            java.lang.Object r11 = r0.k
            kotlin.coroutines.intrinsics.a r5 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r7 = r0.l
            if (r7 == 0) goto L3c
            if (r7 != r6) goto L37
            java.lang.Object r10 = r0.n
            kotlinx.coroutines.flow.o0 r9 = r0.j
            kotlin.p.n(r11)
            goto L4d
        L37:
            com.braze.l1.a(r4)
            r1 = r3
            goto L55
        L3c:
            kotlin.p.n(r11)
            r0.j = r9
            r0.n = r10
            r0.l = r6
            java.lang.Object r11 = r2.invoke(r10, r0)
            if (r11 != r5) goto L4d
            r1 = r5
            goto L55
        L4d:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto L56
        L55:
            return r1
        L56:
            kotlin.jvm.internal.j0 r11 = r9.c
            r11.a = r10
            kotlinx.coroutines.flow.internal.AbortFlowException r10 = new kotlinx.coroutines.flow.internal.AbortFlowException
            r10.<init>(r9)
            throw r10
        L60:
            boolean r0 = r11 instanceof kotlinx.coroutines.flow.n0
            if (r0 == 0) goto L71
            r0 = r11
            kotlinx.coroutines.flow.n0 r0 = (kotlinx.coroutines.flow.n0) r0
            int r7 = r0.l
            r8 = r7 & r5
            if (r8 == 0) goto L71
            int r7 = r7 - r5
            r0.l = r7
            goto L76
        L71:
            kotlinx.coroutines.flow.n0 r0 = new kotlinx.coroutines.flow.n0
            r0.<init>(r9, r11)
        L76:
            java.lang.Object r11 = r0.k
            kotlin.coroutines.intrinsics.a r5 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r7 = r0.l
            if (r7 == 0) goto L8d
            if (r7 != r6) goto L88
            java.lang.Object r10 = r0.n
            kotlinx.coroutines.flow.o0 r9 = r0.j
            kotlin.p.n(r11)
            goto L9e
        L88:
            com.braze.l1.a(r4)
            r1 = r3
            goto La6
        L8d:
            kotlin.p.n(r11)
            r0.j = r9
            r0.n = r10
            r0.l = r6
            java.lang.Object r11 = r2.invoke(r10, r0)
            if (r11 != r5) goto L9e
            r1 = r5
            goto La6
        L9e:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto La7
        La6:
            return r1
        La7:
            kotlin.jvm.internal.j0 r11 = r9.c
            r11.a = r10
            kotlinx.coroutines.flow.internal.AbortFlowException r10 = new kotlinx.coroutines.flow.internal.AbortFlowException
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.o0.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
