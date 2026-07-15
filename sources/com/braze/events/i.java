package com.braze.events;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Class b;

    public /* synthetic */ i(Class cls, int i) {
        this.a = i;
        this.b = cls;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Class cls = this.b;
        switch (i) {
            case 0:
                return d.d(cls);
            case 1:
                return d.b(cls);
            default:
                return d.c(cls);
        }
    }
}
