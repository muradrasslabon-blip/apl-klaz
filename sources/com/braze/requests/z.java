package com.braze.requests;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ com.braze.models.response.d b;

    public /* synthetic */ z(com.braze.models.response.d dVar, int i) {
        this.a = i;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        com.braze.models.response.d dVar = this.b;
        switch (i) {
            case 0:
                return e.b(dVar);
            case 1:
                return w.a(dVar);
            default:
                return x.a(dVar);
        }
    }
}
