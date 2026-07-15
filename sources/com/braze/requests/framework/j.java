package com.braze.requests.framework;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ b b;
    public final /* synthetic */ long c;

    public /* synthetic */ j(b bVar, long j, int i) {
        this.a = i;
        this.b = bVar;
        this.c = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        long j = this.c;
        b bVar = this.b;
        switch (i) {
            case 0:
                return b.a(bVar, j);
            case 1:
                return b.b(bVar, j);
            case 2:
                return b.d(bVar, j);
            default:
                return b.c(bVar, j);
        }
    }
}
