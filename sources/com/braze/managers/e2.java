package com.braze.managers;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ com.braze.models.n b;

    public /* synthetic */ e2(com.braze.models.n nVar, int i) {
        this.a = i;
        this.b = nVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        com.braze.models.n nVar = this.b;
        switch (i) {
            case 0:
                return w.e(nVar);
            case 1:
                return w.f(nVar);
            case 2:
                return w.a(nVar);
            case 3:
                return w.b(nVar);
            case 4:
                return w.c(nVar);
            default:
                return w.d(nVar);
        }
    }
}
