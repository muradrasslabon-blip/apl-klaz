package com.braze.dispatch;

import com.braze.managers.h0;
import com.braze.managers.r;
import com.braze.storage.t1;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ com.braze.models.k b;

    public /* synthetic */ n(com.braze.models.k kVar, int i) {
        this.a = i;
        this.b = kVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        com.braze.models.k kVar = this.b;
        switch (i) {
            case 0:
                return h.a(kVar);
            case 1:
                return h0.b(kVar);
            case 2:
                return r.c(kVar);
            case 3:
                return r.d(kVar);
            case 4:
                return r.e(kVar);
            case 5:
                return r.f(kVar);
            case 6:
                return r.b(kVar);
            case 7:
                return com.braze.storage.j.c(kVar);
            default:
                return t1.b(kVar);
        }
    }
}
