package com.google.firebase.sessions;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements com.google.firebase.sessions.dagger.internal.b {
    public final /* synthetic */ int a;

    public /* synthetic */ s(int i) {
        this.a = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0085, code lost:
    
        if (r7 == r9) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.google.firebase.installations.e] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(com.google.firebase.installations.e r8, kotlin.coroutines.jvm.internal.c r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.google.firebase.sessions.u
            if (r0 == 0) goto L13
            r0 = r9
            com.google.firebase.sessions.u r0 = (com.google.firebase.sessions.u) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            com.google.firebase.sessions.u r0 = new com.google.firebase.sessions.u
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r7 = r0.k
            kotlin.coroutines.intrinsics.a r9 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r1 = r0.m
            java.lang.String r2 = "FirebaseSessions"
            r3 = 2
            r4 = 1
            java.lang.String r5 = ""
            if (r1 == 0) goto L46
            if (r1 == r4) goto L3c
            if (r1 != r3) goto L35
            java.lang.Object r8 = r0.j
            java.lang.String r8 = (java.lang.String) r8
            kotlin.p.n(r7)     // Catch: java.lang.Exception -> L32
            goto L88
        L32:
            r7 = move-exception
            goto L8f
        L35:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r7)
            r7 = 0
            return r7
        L3c:
            java.lang.Object r8 = r0.j
            com.google.firebase.installations.e r8 = (com.google.firebase.installations.e) r8
            kotlin.p.n(r7)     // Catch: java.lang.Exception -> L44
            goto L61
        L44:
            r7 = move-exception
            goto L6d
        L46:
            kotlin.p.n(r7)
            r7 = r8
            com.google.firebase.installations.d r7 = (com.google.firebase.installations.d) r7     // Catch: java.lang.Exception -> L44
            com.google.android.gms.tasks.Task r8 = r7.d()     // Catch: java.lang.Exception -> L44
            r8.getClass()     // Catch: java.lang.Exception -> L69
            r0.j = r7     // Catch: java.lang.Exception -> L69
            r0.m = r4     // Catch: java.lang.Exception -> L69
            java.lang.Object r8 = io.ktor.http.i0.a(r8, r0)     // Catch: java.lang.Exception -> L69
            if (r8 != r9) goto L5e
            goto L87
        L5e:
            r6 = r8
            r8 = r7
            r7 = r6
        L61:
            com.google.firebase.installations.a r7 = (com.google.firebase.installations.a) r7     // Catch: java.lang.Exception -> L44
            java.lang.String r7 = r7.a     // Catch: java.lang.Exception -> L44
            r6 = r8
            r8 = r7
            r7 = r6
            goto L74
        L69:
            r8 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L6d:
            java.lang.String r1 = "Error getting authentication token."
            android.util.Log.w(r2, r1, r7)
            r7 = r8
            r8 = r5
        L74:
            com.google.firebase.installations.d r7 = (com.google.firebase.installations.d) r7     // Catch: java.lang.Exception -> L32
            com.google.android.gms.tasks.Task r7 = r7.c()     // Catch: java.lang.Exception -> L32
            r7.getClass()     // Catch: java.lang.Exception -> L32
            r0.j = r8     // Catch: java.lang.Exception -> L32
            r0.m = r3     // Catch: java.lang.Exception -> L32
            java.lang.Object r7 = io.ktor.http.i0.a(r7, r0)     // Catch: java.lang.Exception -> L32
            if (r7 != r9) goto L88
        L87:
            return r9
        L88:
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L32
            if (r7 != 0) goto L8d
            goto L94
        L8d:
            r5 = r7
            goto L94
        L8f:
            java.lang.String r9 = "Error getting Firebase installation id ."
            android.util.Log.w(r2, r9, r7)
        L94:
            com.google.firebase.sessions.v r7 = new com.google.firebase.sessions.v
            r7.<init>(r5, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.s.a(com.google.firebase.installations.e, kotlin.coroutines.jvm.internal.c):java.lang.Object");
    }

    @Override // javax.inject.a
    public Object get() {
        switch (this.a) {
            case 0:
                return b1.a;
            default:
                return c1.a;
        }
    }
}
