package com.braze.managers;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ r b;

    public /* synthetic */ a2(r rVar, int i) {
        this.a = i;
        this.b = rVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        r rVar = this.b;
        switch (i) {
            case 0:
                return r.c(rVar);
            case 1:
                return r.b(rVar);
            case 2:
                return r.a(rVar);
            case 3:
                return r.f(rVar);
            case 4:
                return r.d(rVar);
            default:
                return r.e(rVar);
        }
    }
}
