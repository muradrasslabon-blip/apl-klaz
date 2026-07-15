package com.braze;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h1 implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ h1(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return BrazeUser.setHomeCity$lambda$21();
            case 1:
                return BrazeUser.setLineId$lambda$38();
            case 2:
                return BrazeUser.removeFromSubscriptionGroup$lambda$30();
            case 3:
                return BrazeUser.addAlias$lambda$4();
            case 4:
                return BrazeUser.addAlias$lambda$5();
            case 5:
                return BrazeUser.setCustomAttribute$lambda$70();
            case 6:
                return BrazeUser.setEmail$lambda$12();
            default:
                return BrazeUser.removeFromCustomAttributeArray$lambda$53();
        }
    }
}
