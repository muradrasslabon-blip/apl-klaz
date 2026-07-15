package com.braze;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Braze b;
    public final /* synthetic */ com.braze.managers.a c;

    public /* synthetic */ y(Braze braze, com.braze.managers.a aVar, int i) {
        this.a = i;
        this.b = braze;
        this.c = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        com.braze.managers.a aVar = this.c;
        Braze braze = this.b;
        switch (i) {
            case 0:
                return Braze.closeSession$lambda$43(braze, aVar);
            default:
                return Braze.openSession$lambda$40(braze, aVar);
        }
    }
}
