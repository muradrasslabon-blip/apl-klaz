package ebk.data.repository.pro_features;

import ebk.data.remote.api_commands.i;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public final i a;
    public final LinkedHashMap b = new LinkedHashMap();

    public d(i iVar) {
        this.a = iVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(java.lang.String r6, kotlin.coroutines.jvm.internal.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof ebk.data.repository.pro_features.c
            if (r0 == 0) goto L13
            r0 = r7
            ebk.data.repository.pro_features.c r0 = (ebk.data.repository.pro_features.c) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            ebk.data.repository.pro_features.c r0 = new ebk.data.repository.pro_features.c
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.l
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.n
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2c
            ebk.data.repository.pro_features.d r5 = r0.k
            java.lang.String r6 = r0.j
            kotlin.p.n(r7)
            goto L5b
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r5)
            return r3
        L32:
            kotlin.p.n(r7)
            java.util.LinkedHashMap r7 = r5.b
            java.lang.Object r7 = r7.get(r6)
            r2 = r7
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L48
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L47
            goto L48
        L47:
            r3 = r7
        L48:
            java.util.List r3 = (java.util.List) r3
            if (r3 != 0) goto L63
            r0.j = r6
            r0.k = r5
            r0.n = r4
            ebk.data.remote.api_commands.i r7 = r5.a
            java.lang.Object r7 = r7.b(r6, r0)
            if (r7 != r1) goto L5b
            return r1
        L5b:
            java.util.List r7 = (java.util.List) r7
            java.util.LinkedHashMap r5 = r5.b
            r5.put(r6, r7)
            return r7
        L63:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.repository.pro_features.d.a(java.lang.String, kotlin.coroutines.jvm.internal.c):java.lang.Object");
    }
}
