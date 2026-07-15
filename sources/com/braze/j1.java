package com.braze;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ j1(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        String str = this.b;
        switch (i) {
            case 0:
                return BrazeUser.setLineId$lambda$41$lambda$40(str);
            case 1:
                return BrazeUser.setLineId$lambda$42(str);
            case 2:
                return BrazeUser.addAlias$lambda$7(str);
            case 3:
                return BrazeUser.removeFromSubscriptionGroup$lambda$32(str);
            case 4:
                return BrazeUser.setCustomAttributeArray$lambda$55(str);
            case 5:
                return BrazeUser.setEmail$lambda$15$lambda$14(str);
            case 6:
                return BrazeUser.setEmail$lambda$16(str);
            case 7:
                return g.a(str);
            default:
                return j0.a(str);
        }
    }
}
