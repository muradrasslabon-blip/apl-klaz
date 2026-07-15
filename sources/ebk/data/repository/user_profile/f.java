package ebk.data.repository.user_profile;

import ebk.data.local.datastore.w;
import kotlin.h;
import kotlinx.coroutines.flow.o;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public final ebk.data.services.user_account.c a;
    public final ebk.data.local.datastore.d b;
    public final h c;

    public f(ebk.data.services.user_account.c cVar, ebk.data.local.datastore.d dVar, h hVar) {
        this.a = cVar;
        this.b = dVar;
        this.c = hVar;
    }

    public final kotlinx.coroutines.flow.h a() {
        return o.m(((w) this.b).i());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(kotlin.coroutines.jvm.internal.c r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ebk.data.repository.user_profile.c
            if (r0 == 0) goto L13
            r0 = r6
            ebk.data.repository.user_profile.c r0 = (ebk.data.repository.user_profile.c) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            ebk.data.repository.user_profile.c r0 = new ebk.data.repository.user_profile.c
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.j
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L2e
            if (r2 != r4) goto L28
            kotlin.p.n(r6)
            goto L3e
        L28:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r5)
            return r3
        L2e:
            kotlin.p.n(r6)
            kotlinx.coroutines.flow.h r5 = r5.a()
            r0.l = r4
            java.lang.Object r6 = kotlinx.coroutines.flow.o.t(r5, r0)
            if (r6 != r1) goto L3e
            return r1
        L3e:
            ebk.data.entities.models.user_profile.UserProfile r6 = (ebk.data.entities.models.user_profile.UserProfile) r6
            if (r6 == 0) goto L50
            boolean r5 = r6.n
            if (r5 == 0) goto L49
            java.lang.String r5 = "PRO"
            return r5
        L49:
            boolean r5 = r6.o
            if (r5 == 0) goto L50
            java.lang.String r5 = "RETI"
            return r5
        L50:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.repository.user_profile.f.b(kotlin.coroutines.jvm.internal.c):java.lang.Object");
    }

    public final Object c(kotlin.coroutines.jvm.internal.c cVar) {
        return o.t(((w) this.b).i(), cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(java.lang.String r5, ebk.data.entities.models.user_profile.g r6, kotlin.coroutines.jvm.internal.c r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof ebk.data.repository.user_profile.d
            if (r0 == 0) goto L13
            r0 = r7
            ebk.data.repository.user_profile.d r0 = (ebk.data.repository.user_profile.d) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            ebk.data.repository.user_profile.d r0 = new ebk.data.repository.user_profile.d
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.j
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 1
            if (r2 == 0) goto L2e
            if (r2 != r3) goto L27
            kotlin.p.n(r7)     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4c
            goto L42
        L27:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r4)
            r4 = 0
            return r4
        L2e:
            kotlin.p.n(r7)
            kotlin.h r4 = r4.c     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4c
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4c
            ebk.data.remote.api_commands.s1 r4 = (ebk.data.remote.api_commands.s1) r4     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4c
            r0.l = r3     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4c
            java.lang.Object r7 = r4.h(r5, r6, r0)     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4c
            if (r7 != r1) goto L42
            return r1
        L42:
            ebk.data.entities.models.user_profile.UserProfile r7 = (ebk.data.entities.models.user_profile.UserProfile) r7     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> L4c
            return r7
        L45:
            r4 = move-exception
            kotlin.n r5 = new kotlin.n
            r5.<init>(r4)
            return r5
        L4c:
            r4 = move-exception
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.repository.user_profile.f.d(java.lang.String, ebk.data.entities.models.user_profile.g, kotlin.coroutines.jvm.internal.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(kotlin.coroutines.jvm.internal.c r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof ebk.data.repository.user_profile.e
            if (r0 == 0) goto L13
            r0 = r7
            ebk.data.repository.user_profile.e r0 = (ebk.data.repository.user_profile.e) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            ebk.data.repository.user_profile.e r0 = new ebk.data.repository.user_profile.e
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.k
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.m
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            java.lang.Object r6 = r0.j
            kotlin.p.n(r7)
            goto L93
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r6)
            return r3
        L33:
            java.lang.Object r2 = r0.j
            ebk.data.repository.user_profile.f r2 = (ebk.data.repository.user_profile.f) r2
            kotlin.p.n(r7)     // Catch: java.lang.Throwable -> L3b
            goto L68
        L3b:
            r7 = move-exception
            goto L6b
        L3d:
            kotlin.p.n(r7)
            ebk.data.services.user_account.c r7 = r6.a
            r2 = r7
            ebk.data.services.user_account.b r2 = (ebk.data.services.user_account.b) r2
            boolean r2 = r2.b()
            if (r2 == 0) goto L95
            kotlin.h r2 = r6.c     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L3b
            ebk.data.remote.api_commands.s1 r2 = (ebk.data.remote.api_commands.s1) r2     // Catch: java.lang.Throwable -> L3b
            ebk.data.services.user_account.b r7 = (ebk.data.services.user_account.b) r7     // Catch: java.lang.Throwable -> L3b
            ebk.data.entities.models.auth.f r7 = r7.a()     // Catch: java.lang.Throwable -> L3b
            java.lang.String r7 = r7.b()     // Catch: java.lang.Throwable -> L3b
            r0.j = r3     // Catch: java.lang.Throwable -> L3b
            r0.m = r5     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r7 = r2.d(r7, r0)     // Catch: java.lang.Throwable -> L3b
            if (r7 != r1) goto L68
            goto L91
        L68:
            ebk.data.entities.models.user_profile.UserProfile r7 = (ebk.data.entities.models.user_profile.UserProfile) r7     // Catch: java.lang.Throwable -> L3b
            goto L71
        L6b:
            kotlin.n r2 = new kotlin.n
            r2.<init>(r7)
            r7 = r2
        L71:
            java.lang.Throwable r2 = kotlin.o.a(r7)
            if (r2 == 0) goto L7c
            timber.log.a r3 = timber.log.c.a
            r3.d(r2)
        L7c:
            boolean r2 = r7 instanceof kotlin.n
            if (r2 != 0) goto L94
            r2 = r7
            ebk.data.entities.models.user_profile.UserProfile r2 = (ebk.data.entities.models.user_profile.UserProfile) r2
            r0.j = r7
            r0.m = r4
            ebk.data.local.datastore.d r6 = r6.b
            ebk.data.local.datastore.w r6 = (ebk.data.local.datastore.w) r6
            java.lang.Object r6 = r6.l(r2, r0)
            if (r6 != r1) goto L92
        L91:
            return r1
        L92:
            r6 = r7
        L93:
            r7 = r6
        L94:
            return r7
        L95:
            java.lang.Throwable r6 = new java.lang.Throwable
            java.lang.String r7 = "User is not authenticated!"
            r6.<init>(r7)
            kotlin.n r7 = new kotlin.n
            r7.<init>(r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.repository.user_profile.f.e(kotlin.coroutines.jvm.internal.c):java.lang.Object");
    }
}
