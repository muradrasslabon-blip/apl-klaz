package ebk.data.repository.ad_capping;

import de.kleinanzeigen.liberty.compose.i;
import ebk.data.services.user_account.c;
import kotlin.r;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final ebk.data.remote.a a;
    public final c b;
    public ebk.data.entities.models.ad.capping.c c;
    public final r d = new r(new i(this, 12));

    public b(ebk.data.remote.a aVar, c cVar) {
        this.a = aVar;
        this.b = cVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0043, code lost:
    
        if (r7.a == null) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(boolean r6, kotlin.coroutines.jvm.internal.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof ebk.data.repository.ad_capping.a
            if (r0 == 0) goto L13
            r0 = r7
            ebk.data.repository.ad_capping.a r0 = (ebk.data.repository.ad_capping.a) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            ebk.data.repository.ad_capping.a r0 = new ebk.data.repository.ad_capping.a
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.l
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.n
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            ebk.data.repository.ad_capping.b r5 = r0.k
            ebk.data.repository.ad_capping.b r6 = r0.j
            kotlin.p.n(r7)     // Catch: java.lang.Throwable -> L2c
            goto L67
        L2c:
            r5 = move-exception
            goto L6e
        L2e:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r5)
            return r3
        L34:
            kotlin.p.n(r7)
            if (r6 != 0) goto L45
            ebk.data.entities.models.ad.capping.c r6 = r5.c     // Catch: java.lang.Throwable -> L2c
            if (r6 == 0) goto L45
            ebk.data.entities.models.ad.capping.i r7 = r6.b     // Catch: java.lang.Throwable -> L2c
            if (r7 == 0) goto L45
            ebk.data.entities.models.ad.capping.f r7 = r7.a     // Catch: java.lang.Throwable -> L2c
            if (r7 != 0) goto L73
        L45:
            kotlin.r r6 = r5.d     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r6 = r6.getValue()     // Catch: java.lang.Throwable -> L2c
            ebk.data.remote.api_commands.c r6 = (ebk.data.remote.api_commands.c) r6     // Catch: java.lang.Throwable -> L2c
            ebk.data.services.user_account.c r7 = r5.b     // Catch: java.lang.Throwable -> L2c
            ebk.data.services.user_account.b r7 = (ebk.data.services.user_account.b) r7     // Catch: java.lang.Throwable -> L2c
            ebk.data.entities.models.auth.f r7 = r7.a()     // Catch: java.lang.Throwable -> L2c
            java.lang.String r7 = r7.b()     // Catch: java.lang.Throwable -> L2c
            r0.j = r5     // Catch: java.lang.Throwable -> L2c
            r0.k = r5     // Catch: java.lang.Throwable -> L2c
            r0.n = r4     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r7 = r6.a(r7, r0)     // Catch: java.lang.Throwable -> L2c
            if (r7 != r1) goto L66
            return r1
        L66:
            r6 = r5
        L67:
            ebk.data.entities.models.ad.capping.c r7 = (ebk.data.entities.models.ad.capping.c) r7     // Catch: java.lang.Throwable -> L2c
            r5.c = r7     // Catch: java.lang.Throwable -> L2c
            ebk.data.entities.models.ad.capping.c r6 = r6.c     // Catch: java.lang.Throwable -> L2c
            goto L73
        L6e:
            kotlin.n r6 = new kotlin.n
            r6.<init>(r5)
        L73:
            boolean r5 = r6 instanceof kotlin.n
            if (r5 == 0) goto L78
            goto L79
        L78:
            r3 = r6
        L79:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.repository.ad_capping.b.a(boolean, kotlin.coroutines.jvm.internal.c):java.lang.Object");
    }
}
