package ebk.data.repository.vip;

import ebk.data.local.datastore.d;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final d a;

    public c(d dVar) {
        this.a = dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlin.coroutines.jvm.internal.c r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ebk.data.repository.vip.b
            if (r0 == 0) goto L13
            r0 = r5
            ebk.data.repository.vip.b r0 = (ebk.data.repository.vip.b) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            ebk.data.repository.vip.b r0 = new ebk.data.repository.vip.b
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.j
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 1
            if (r2 == 0) goto L2e
            if (r2 != r3) goto L27
            kotlin.p.n(r5)
            goto L3e
        L27:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r4)
            r4 = 0
            return r4
        L2e:
            kotlin.p.n(r5)
            r0.l = r3
            ebk.data.local.datastore.d r4 = r4.a
            ebk.data.local.datastore.w r4 = (ebk.data.local.datastore.w) r4
            java.lang.Object r5 = r4.h(r0)
            if (r5 != r1) goto L3e
            return r1
        L3e:
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L64
            r4 = 10
            java.lang.Long r4 = kotlin.text.v.l(r4, r5)
            if (r4 == 0) goto L64
            long r4 = r4.longValue()
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r4
            r4 = 86400000(0x5265c00, double:4.2687272E-316)
            long r0 = r0 / r4
            r4 = 30
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 < 0) goto L5e
            goto L5f
        L5e:
            r3 = 0
        L5f:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            return r4
        L64:
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.repository.vip.c.a(kotlin.coroutines.jvm.internal.c):java.lang.Object");
    }
}
