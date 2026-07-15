package com.braze.communication;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ com.braze.requests.util.d b;

    public /* synthetic */ h(com.braze.requests.util.d dVar, int i) {
        this.a = i;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        com.braze.requests.util.d dVar = this.b;
        switch (i) {
            case 0:
                return b.a(dVar);
            default:
                return com.braze.requests.e.a(dVar);
        }
    }
}
