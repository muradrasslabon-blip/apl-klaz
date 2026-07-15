package com.braze.dispatch;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ f b;

    public /* synthetic */ j(f fVar, int i) {
        this.a = i;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        f fVar = this.b;
        switch (i) {
            case 0:
                return f.a(fVar);
            case 1:
                return f.c(fVar);
            case 2:
                return f.d(fVar);
            default:
                return f.b(fVar);
        }
    }
}
