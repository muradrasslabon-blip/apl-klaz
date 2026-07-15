package com.braze.triggers.actions;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ com.braze.triggers.events.b b;

    public /* synthetic */ j(com.braze.triggers.events.b bVar, int i) {
        this.a = i;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        com.braze.triggers.events.b bVar = this.b;
        switch (i) {
            case 0:
                return c.c(bVar);
            case 1:
                return c.d(bVar);
            case 2:
                return com.braze.triggers.managers.f.b(bVar);
            case 3:
                return com.braze.triggers.managers.f.c(bVar);
            default:
                return com.braze.triggers.managers.f.e(bVar);
        }
    }
}
