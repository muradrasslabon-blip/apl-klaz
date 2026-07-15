package com.braze.requests.framework;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ g b;
    public final /* synthetic */ long c;

    public /* synthetic */ o(g gVar, long j, int i) {
        this.a = i;
        this.b = gVar;
        this.c = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        long j = this.c;
        g gVar = this.b;
        switch (i) {
            case 0:
                return g.b(gVar, j);
            default:
                return g.a(gVar, j);
        }
    }
}
