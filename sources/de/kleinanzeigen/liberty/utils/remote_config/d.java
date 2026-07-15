package de.kleinanzeigen.liberty.utils.remote_config;

import ebk.ui.auth.authentication.usecases.t;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public static final d a = new d();
    public static t b;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(java.lang.String r5, boolean r6, kotlin.coroutines.jvm.internal.c r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof de.kleinanzeigen.liberty.utils.remote_config.b
            if (r0 == 0) goto L13
            r0 = r7
            de.kleinanzeigen.liberty.utils.remote_config.b r0 = (de.kleinanzeigen.liberty.utils.remote_config.b) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            de.kleinanzeigen.liberty.utils.remote_config.b r0 = new de.kleinanzeigen.liberty.utils.remote_config.b
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r4 = r0.j
            kotlin.coroutines.intrinsics.a r7 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r1 = r0.l
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2f
            if (r1 != r3) goto L28
            kotlin.p.n(r4)
            goto L3f
        L28:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r4)
            r4 = 0
            return r4
        L2f:
            kotlin.p.n(r4)
            ebk.ui.auth.authentication.usecases.t r4 = de.kleinanzeigen.liberty.utils.remote_config.d.b
            if (r4 == 0) goto L49
            r0.l = r3
            java.lang.Object r4 = r4.m(r5, r6, r0)
            if (r4 != r7) goto L3f
            return r7
        L3f:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L4c
        L47:
            r2 = r3
            goto L4c
        L49:
            if (r6 == 0) goto L4c
            goto L47
        L4c:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: de.kleinanzeigen.liberty.utils.remote_config.d.a(java.lang.String, boolean, kotlin.coroutines.jvm.internal.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(int r7, java.lang.String r8, kotlin.coroutines.jvm.internal.c r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof de.kleinanzeigen.liberty.utils.remote_config.c
            if (r0 == 0) goto L13
            r0 = r9
            de.kleinanzeigen.liberty.utils.remote_config.c r0 = (de.kleinanzeigen.liberty.utils.remote_config.c) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            de.kleinanzeigen.liberty.utils.remote_config.c r0 = new de.kleinanzeigen.liberty.utils.remote_config.c
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r6 = r0.j
            kotlin.coroutines.intrinsics.a r9 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r1 = r0.l
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L2a
            kotlin.p.n(r6)     // Catch: java.lang.ClassCastException -> L28
            goto L63
        L28:
            r6 = move-exception
            goto L70
        L2a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r6)
            return r2
        L30:
            kotlin.p.n(r6)
            ebk.ui.auth.authentication.usecases.t r6 = de.kleinanzeigen.liberty.utils.remote_config.d.b     // Catch: java.lang.ClassCastException -> L28
            if (r6 == 0) goto L6a
            long r4 = (long) r7     // Catch: java.lang.ClassCastException -> L28
            r0.l = r3     // Catch: java.lang.ClassCastException -> L28
            java.lang.Long r7 = new java.lang.Long     // Catch: java.lang.ClassCastException -> L28
            r7.<init>(r4)     // Catch: java.lang.ClassCastException -> L28
            java.lang.Object r6 = r6.c     // Catch: java.lang.Throwable -> L50
            com.google.firebase.remoteconfig.b r6 = (com.google.firebase.remoteconfig.b) r6     // Catch: java.lang.Throwable -> L50
            if (r6 == 0) goto L52
            com.google.firebase.remoteconfig.internal.j r6 = r6.h     // Catch: java.lang.Throwable -> L50
            com.google.firebase.remoteconfig.internal.p r6 = r6.b(r8)     // Catch: java.lang.Throwable -> L50
            java.lang.Object r6 = com.adyen.checkout.components.core.internal.util.a.v(r6, r7)     // Catch: java.lang.Throwable -> L50
            goto L5a
        L50:
            r6 = move-exception
            goto L54
        L52:
            r6 = r7
            goto L5a
        L54:
            kotlin.n r8 = new kotlin.n     // Catch: java.lang.ClassCastException -> L28
            r8.<init>(r6)     // Catch: java.lang.ClassCastException -> L28
            r6 = r8
        L5a:
            boolean r8 = r6 instanceof kotlin.n     // Catch: java.lang.ClassCastException -> L28
            if (r8 == 0) goto L60
            r6 = r7
        L60:
            if (r6 != r9) goto L63
            return r9
        L63:
            java.lang.Number r6 = (java.lang.Number) r6     // Catch: java.lang.ClassCastException -> L28
            long r6 = r6.longValue()     // Catch: java.lang.ClassCastException -> L28
            int r7 = (int) r6     // Catch: java.lang.ClassCastException -> L28
        L6a:
            java.lang.Integer r6 = new java.lang.Integer     // Catch: java.lang.ClassCastException -> L28
            r6.<init>(r7)     // Catch: java.lang.ClassCastException -> L28
            return r6
        L70:
            ebk.util.sponsored_ads.liberty_config.c r7 = de.kleinanzeigen.liberty.utils.logging.a.a
            r7 = 6
            de.kleinanzeigen.liberty.utils.logging.a.a(r7, r2, r6)
            java.lang.Integer r6 = new java.lang.Integer
            r7 = 0
            r6.<init>(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: de.kleinanzeigen.liberty.utils.remote_config.d.b(int, java.lang.String, kotlin.coroutines.jvm.internal.c):java.lang.Object");
    }
}
