package com.braze;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ double c;
    public final /* synthetic */ double d;

    public /* synthetic */ f1(String str, double d, double d2, int i) {
        this.a = i;
        this.b = str;
        this.c = d;
        this.d = d2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        double d = this.d;
        double d2 = this.c;
        String str = this.b;
        switch (i) {
            case 0:
                return BrazeUser.setLocationCustomAttribute$lambda$66(str, d2, d);
            default:
                return com.braze.models.outgoing.event.a.b(str, d2, d);
        }
    }
}
