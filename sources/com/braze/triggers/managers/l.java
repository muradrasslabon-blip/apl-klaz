package com.braze.triggers.managers;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ com.braze.triggers.actions.a b;
    public final /* synthetic */ long c;

    public /* synthetic */ l(com.braze.triggers.actions.a aVar, long j, int i) {
        this.a = i;
        this.b = aVar;
        this.c = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        long j = this.c;
        com.braze.triggers.actions.a aVar = this.b;
        switch (i) {
            case 0:
                return f.a(aVar, j);
            default:
                return h.a(aVar, j);
        }
    }
}
