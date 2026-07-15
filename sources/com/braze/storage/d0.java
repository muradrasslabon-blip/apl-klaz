package com.braze.storage;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d0 implements kotlinx.coroutines.flow.i {
    public final /* synthetic */ kotlinx.coroutines.flow.i a;
    public final /* synthetic */ androidx.datastore.preferences.core.d b;
    public final /* synthetic */ Object c;

    public d0(kotlinx.coroutines.flow.i iVar, androidx.datastore.preferences.core.d dVar, Object obj) {
        this.a = iVar;
        this.b = dVar;
        this.c = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.braze.storage.c0
            if (r0 == 0) goto L13
            r0 = r6
            com.braze.storage.c0 r0 = (com.braze.storage.c0) r0
            int r1 = r0.b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.b = r1
            goto L18
        L13:
            com.braze.storage.c0 r0 = new com.braze.storage.c0
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.a
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.b
            r3 = 1
            if (r2 == 0) goto L2e
            if (r2 != r3) goto L27
            kotlin.p.n(r6)
            goto L48
        L27:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r4)
            r4 = 0
            return r4
        L2e:
            kotlin.p.n(r6)
            kotlinx.coroutines.flow.i r6 = r4.a
            androidx.datastore.preferences.core.f r5 = (androidx.datastore.preferences.core.f) r5
            androidx.datastore.preferences.core.d r2 = r4.b
            java.lang.Object r5 = r5.b(r2)
            if (r5 != 0) goto L3f
            java.lang.Object r5 = r4.c
        L3f:
            r0.b = r3
            java.lang.Object r4 = r6.emit(r5, r0)
            if (r4 != r1) goto L48
            return r1
        L48:
            kotlin.c0 r4 = kotlin.c0.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.storage.d0.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
