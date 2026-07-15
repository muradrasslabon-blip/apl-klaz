package com.braze.models;

import com.braze.storage.FeatureFlagsDataStoreProvider$Companion;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ FeatureFlag b;

    public /* synthetic */ l(FeatureFlag featureFlag, int i) {
        this.a = i;
        this.b = featureFlag;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        FeatureFlag featureFlag = this.b;
        switch (i) {
            case 0:
                return FeatureFlag.properties_delegate$lambda$1(featureFlag);
            case 1:
                return FeatureFlag._init_$lambda$4(featureFlag);
            case 2:
                return FeatureFlag.properties_delegate$lambda$1$lambda$0(featureFlag);
            case 3:
                return FeatureFlag._init_$lambda$4$lambda$3(featureFlag);
            default:
                return FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagStorageToJson$lambda$6$lambda$4(featureFlag);
        }
    }
}
