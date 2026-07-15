package com.braze;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Class b;

    public /* synthetic */ n0(Class cls, int i) {
        this.a = i;
        this.b = cls;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Class cls = this.b;
        switch (i) {
            case 0:
                return Braze.removeSingleSubscription$lambda$129(cls);
            default:
                return Braze.addSingleSynchronousSubscription$lambda$125(cls);
        }
    }
}
