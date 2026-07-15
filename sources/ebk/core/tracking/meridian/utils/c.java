package ebk.core.tracking.meridian.utils;

import ebk.data.remote.api_commands.o0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final o0 a;
    public ebk.data.entities.models.location.n b;

    public c(o0 o0Var) {
        this.a = o0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(java.lang.String r6, kotlin.coroutines.jvm.internal.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof ebk.core.tracking.meridian.utils.b
            if (r0 == 0) goto L13
            r0 = r7
            ebk.core.tracking.meridian.utils.b r0 = (ebk.core.tracking.meridian.utils.b) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            ebk.core.tracking.meridian.utils.b r0 = new ebk.core.tracking.meridian.utils.b
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.j
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L30
            if (r2 != r3) goto L2a
            kotlin.p.n(r7)     // Catch: java.lang.Exception -> L28 java.util.concurrent.CancellationException -> L7a
            goto L65
        L28:
            r6 = move-exception
            goto L68
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r5)
            return r4
        L30:
            kotlin.p.n(r7)
            java.lang.String r7 = "0"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L46
            ebk.data.entities.models.location.m r5 = ebk.data.entities.models.location.n.Companion
            r5.getClass()
            ebk.data.entities.models.location.n r5 = new ebk.data.entities.models.location.n
            r5.<init>()
            return r5
        L46:
            int r7 = r6.length()
            if (r7 <= 0) goto L7c
            ebk.data.entities.models.location.n r7 = r5.b
            if (r7 == 0) goto L53
            java.lang.String r7 = r7.i
            goto L54
        L53:
            r7 = r4
        L54:
            boolean r7 = kotlin.jvm.internal.n.d(r7, r6)
            if (r7 != 0) goto L7c
            ebk.data.remote.api_commands.o0 r7 = r5.a     // Catch: java.lang.Exception -> L28 java.util.concurrent.CancellationException -> L7a
            r0.l = r3     // Catch: java.lang.Exception -> L28 java.util.concurrent.CancellationException -> L7a
            java.lang.Object r7 = r7.a(r6, r0)     // Catch: java.lang.Exception -> L28 java.util.concurrent.CancellationException -> L7a
            if (r7 != r1) goto L65
            return r1
        L65:
            ebk.data.entities.models.location.n r7 = (ebk.data.entities.models.location.n) r7     // Catch: java.lang.Exception -> L28 java.util.concurrent.CancellationException -> L7a
            goto L6d
        L68:
            kotlin.n r7 = new kotlin.n
            r7.<init>(r6)
        L6d:
            boolean r6 = r7 instanceof kotlin.n
            if (r6 == 0) goto L72
            r7 = r4
        L72:
            ebk.data.entities.models.location.n r7 = (ebk.data.entities.models.location.n) r7
            if (r7 == 0) goto L79
            r5.b = r7
            r4 = r7
        L79:
            return r4
        L7a:
            r5 = move-exception
            throw r5
        L7c:
            ebk.data.entities.models.location.n r5 = r5.b
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.core.tracking.meridian.utils.c.a(java.lang.String, kotlin.coroutines.jvm.internal.c):java.lang.Object");
    }
}
