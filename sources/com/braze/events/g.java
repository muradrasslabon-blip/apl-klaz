package com.braze.events;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ com.braze.triggers.actions.a b;

    public /* synthetic */ g(com.braze.triggers.actions.a aVar, int i) {
        this.a = i;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        com.braze.triggers.actions.a aVar = this.b;
        switch (i) {
            case 0:
                return a.a(aVar);
            case 1:
                return com.braze.triggers.managers.a.a(aVar);
            case 2:
                return com.braze.triggers.managers.b.b(aVar);
            case 3:
                return com.braze.triggers.managers.b.c(aVar);
            case 4:
                return com.braze.triggers.managers.f.f(aVar);
            case 5:
                return com.braze.triggers.managers.f.d(aVar);
            case 6:
                return com.braze.triggers.managers.f.g(aVar);
            case 7:
                return com.braze.triggers.managers.f.c(aVar);
            case 8:
                return com.braze.triggers.managers.h.c(aVar);
            case 9:
                return com.braze.triggers.managers.h.a(aVar);
            default:
                return com.braze.triggers.managers.h.b(aVar);
        }
    }
}
