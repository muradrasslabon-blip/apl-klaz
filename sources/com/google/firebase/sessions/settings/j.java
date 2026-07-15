package com.google.firebase.sessions.settings;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {
    public final o a;
    public final o b;

    public j(o oVar, o oVar2) {
        oVar.getClass();
        oVar2.getClass();
        this.a = oVar;
        this.b = oVar2;
    }

    public final double a() {
        Double dC = this.a.c();
        if (dC != null) {
            double dDoubleValue = dC.doubleValue();
            if (0.0d <= dDoubleValue && dDoubleValue <= 1.0d) {
                return dDoubleValue;
            }
        }
        Double dC2 = this.b.c();
        if (dC2 != null) {
            double dDoubleValue2 = dC2.doubleValue();
            if (0.0d <= dDoubleValue2 && dDoubleValue2 <= 1.0d) {
                return dDoubleValue2;
            }
        }
        return 1.0d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (r6.d(r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(kotlin.coroutines.jvm.internal.c r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.google.firebase.sessions.settings.i
            if (r0 == 0) goto L13
            r0 = r7
            com.google.firebase.sessions.settings.i r0 = (com.google.firebase.sessions.settings.i) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            com.google.firebase.sessions.settings.i r0 = new com.google.firebase.sessions.settings.i
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.k
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.m
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            kotlin.p.n(r7)
            goto L54
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r6)
            return r3
        L31:
            com.google.firebase.sessions.settings.j r6 = r0.j
            kotlin.p.n(r7)
            goto L47
        L37:
            kotlin.p.n(r7)
            r0.j = r6
            r0.m = r5
            com.google.firebase.sessions.settings.o r7 = r6.a
            java.lang.Object r7 = r7.d(r0)
            if (r7 != r1) goto L47
            goto L53
        L47:
            com.google.firebase.sessions.settings.o r6 = r6.b
            r0.j = r3
            r0.m = r4
            java.lang.Object r6 = r6.d(r0)
            if (r6 != r1) goto L54
        L53:
            return r1
        L54:
            kotlin.c0 r6 = kotlin.c0.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.settings.j.b(kotlin.coroutines.jvm.internal.c):java.lang.Object");
    }
}
