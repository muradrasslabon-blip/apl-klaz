package com.braze.managers;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ w b;

    public /* synthetic */ d2(int i, w wVar) {
        this.a = i;
        this.b = wVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        w wVar = this.b;
        switch (i) {
            case 0:
                return w.a(wVar);
            case 1:
                return w.d(wVar);
            case 2:
                return w.e(wVar);
            case 3:
                return w.b(wVar);
            default:
                return w.c(wVar);
        }
    }
}
