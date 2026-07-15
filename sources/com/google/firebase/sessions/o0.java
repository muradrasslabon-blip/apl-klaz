package com.google.firebase.sessions;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o0 {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final com.google.firebase.g a;
    public final com.google.firebase.installations.e b;
    public final com.google.firebase.sessions.settings.j c;
    public final l d;
    public final kotlin.coroutines.f e;

    public o0(com.google.firebase.g gVar, com.google.firebase.installations.e eVar, com.google.firebase.sessions.settings.j jVar, l lVar, kotlin.coroutines.f fVar) {
        gVar.getClass();
        eVar.getClass();
        jVar.getClass();
        lVar.getClass();
        fVar.getClass();
        this.a = gVar;
        this.b = eVar;
        this.c = jVar;
        this.d = lVar;
        this.e = fVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0081, code lost:
    
        if (r6.b(r0) == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(com.google.firebase.sessions.o0 r5, kotlin.coroutines.jvm.internal.c r6) {
        /*
            boolean r0 = r6 instanceof com.google.firebase.sessions.n0
            if (r0 == 0) goto L13
            r0 = r6
            com.google.firebase.sessions.n0 r0 = (com.google.firebase.sessions.n0) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            com.google.firebase.sessions.n0 r0 = new com.google.firebase.sessions.n0
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.k
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.m
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2c
            com.google.firebase.sessions.o0 r5 = r0.j
            kotlin.p.n(r6)
            goto L84
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r5)
            r5 = 0
            return r5
        L33:
            com.google.firebase.sessions.o0 r5 = r0.j
            kotlin.p.n(r6)
            goto L49
        L39:
            kotlin.p.n(r6)
            com.google.firebase.sessions.api.c r6 = com.google.firebase.sessions.api.c.a
            r0.j = r5
            r0.m = r4
            java.lang.Object r6 = r6.b(r0)
            if (r6 != r1) goto L49
            goto L83
        L49:
            java.util.Map r6 = (java.util.Map) r6
            java.util.Collection r6 = r6.values()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r2 = r6 instanceof java.util.Collection
            if (r2 == 0) goto L5f
            r2 = r6
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L5f
            goto Lb6
        L5f:
            java.util.Iterator r6 = r6.iterator()
        L63:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto Lb6
            java.lang.Object r2 = r6.next()
            com.google.firebase.crashlytics.internal.common.j r2 = (com.google.firebase.crashlytics.internal.common.j) r2
            androidx.camera.camera2.pipe.compat.e4 r2 = r2.a
            boolean r2 = r2.A()
            if (r2 == 0) goto L63
            com.google.firebase.sessions.settings.j r6 = r5.c
            r0.j = r5
            r0.m = r3
            java.lang.Object r6 = r6.b(r0)
            if (r6 != r1) goto L84
        L83:
            return r1
        L84:
            com.google.firebase.sessions.settings.j r6 = r5.c
            com.google.firebase.sessions.settings.o r0 = r6.a
            java.lang.Boolean r0 = r0.a()
            if (r0 == 0) goto L93
            boolean r4 = r0.booleanValue()
            goto L9f
        L93:
            com.google.firebase.sessions.settings.o r6 = r6.b
            java.lang.Boolean r6 = r6.a()
            if (r6 == 0) goto L9f
            boolean r4 = r6.booleanValue()
        L9f:
            if (r4 != 0) goto La4
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        La4:
            com.google.firebase.sessions.settings.j r5 = r5.c
            double r5 = r5.a()
            double r0 = com.google.firebase.sessions.o0.f
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 > 0) goto Lb3
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        Lb3:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        Lb6:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.o0.a(com.google.firebase.sessions.o0, kotlin.coroutines.jvm.internal.c):java.lang.Object");
    }
}
