package com.braze.managers;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ d b;

    public /* synthetic */ k1(d dVar, int i) {
        this.a = i;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        d dVar = this.b;
        switch (i) {
            case 0:
                return f.a(dVar);
            case 1:
                return f.b(dVar);
            case 2:
                return g.b(dVar);
            case 3:
                return g.c(dVar);
            case 4:
                return j.a(dVar);
            default:
                return j.b(dVar);
        }
    }
}
