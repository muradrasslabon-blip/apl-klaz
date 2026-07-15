package com.braze.managers;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ k0 b;

    public /* synthetic */ v1(k0 k0Var, int i) {
        this.a = i;
        this.b = k0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        k0 k0Var = this.b;
        switch (i) {
            case 0:
                return k0.b(k0Var);
            default:
                return k0.a(k0Var);
        }
    }
}
