package com.braze.storage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ j0(Boolean bool, String str, int i) {
        this.a = i;
        this.b = bool;
        this.c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        String str = this.c;
        Boolean bool = this.b;
        switch (i) {
            case 0:
                return BannersDataStoreProvider$Companion.migrateBannerImpressionMapToJson$lambda$9$lambda$8(bool, str);
            default:
                return FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagImpressionMapToJson$lambda$12$lambda$11(bool, str);
        }
    }
}
