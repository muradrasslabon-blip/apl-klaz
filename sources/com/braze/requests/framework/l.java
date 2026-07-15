package com.braze.requests.framework;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ h b;
    public final /* synthetic */ long c;

    public /* synthetic */ l(long j, h hVar) {
        this.a = 2;
        this.c = j;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        long j = this.c;
        h hVar = this.b;
        switch (i) {
            case 0:
                return b.a(hVar, j);
            case 1:
                return e.a(hVar, j);
            case 2:
                return g.b(j, hVar);
            case 3:
                return h.a(hVar, j);
            case 4:
                return com.braze.requests.framework.queue.i.b(hVar, j);
            default:
                return com.braze.requests.framework.queue.i.c(hVar, j);
        }
    }

    public /* synthetic */ l(h hVar, long j, int i) {
        this.a = i;
        this.b = hVar;
        this.c = j;
    }
}
