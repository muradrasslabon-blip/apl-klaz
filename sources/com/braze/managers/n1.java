package com.braze.managers;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ com.braze.events.internal.o b;

    public /* synthetic */ n1(com.braze.events.internal.o oVar, int i) {
        this.a = i;
        this.b = oVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        com.braze.events.internal.o oVar = this.b;
        switch (i) {
            case 0:
                return g0.a(oVar);
            default:
                return com.braze.requests.framework.g.a(oVar);
        }
    }
}
