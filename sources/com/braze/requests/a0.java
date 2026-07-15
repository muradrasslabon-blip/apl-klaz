package com.braze.requests;

import com.braze.storage.BannersDataStoreProvider$Companion;
import com.braze.storage.ContentCardsDataStoreProvider$Companion;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.EventDuplicationValidatorDataStoreProvider$Companion;
import com.braze.storage.FeatureFlagsDataStoreProvider$Companion;
import com.braze.storage.PushDeliveryDataStoreProvider$Companion;
import com.braze.storage.PushMaxDataStoreProvider$Companion;
import com.braze.storage.SdkMetadataDataStoreProvider$Companion;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a0 implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ a0(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return s.m();
            case 1:
                return s.l();
            case 2:
                return w.l();
            case 3:
                return x.d();
            case 4:
                return y.l();
            case 5:
                return BannersDataStoreProvider$Companion.migrateBannerStorageToJson$lambda$0();
            case 6:
                return BannersDataStoreProvider$Companion.migrateBannerStorageToJson$lambda$6();
            case 7:
                return BannersDataStoreProvider$Companion.migrateBannerImpressionMapToJson$lambda$7();
            case 8:
                return BannersDataStoreProvider$Companion.migrateBannerImpressionMapToJson$lambda$11$lambda$10();
            case 9:
                return BannersDataStoreProvider$Companion.migrateBannerImpressionMapToJson$lambda$12();
            case 10:
                return ContentCardsDataStoreProvider$Companion.migrateContentCardsStorageToJson$lambda$0();
            case 11:
                return ContentCardsDataStoreProvider$Companion.migrateContentCardsStorageToJson$lambda$6();
            case 12:
                return ContentCardsDataStoreProvider$Companion.migrateContentCardsMetadataToJson$lambda$7();
            case 13:
                return ContentCardsDataStoreProvider$Companion.migrateContentCardsMetadataToJson$lambda$8();
            case 14:
                return ContentCardsDataStoreProvider$Companion.migrateContentCardsMetadataToJson$lambda$9();
            case 15:
                return DataStoreProvider.publishException$lambda$11();
            case 16:
                return EventDuplicationValidatorDataStoreProvider$Companion.migrateEventDuplicationMap$lambda$0();
            case 17:
                return EventDuplicationValidatorDataStoreProvider$Companion.migrateEventDuplicationMap$lambda$4();
            case 18:
                return FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagStorageToJson$lambda$0();
            case 19:
                return FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagStorageToJson$lambda$8$lambda$7();
            case 20:
                return FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagStorageToJson$lambda$9();
            case 21:
                return FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagImpressionMapToJson$lambda$10();
            case 22:
                return FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagImpressionMapToJson$lambda$14$lambda$13();
            case 23:
                return FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagImpressionMapToJson$lambda$15();
            case 24:
                return PushDeliveryDataStoreProvider$Companion.migratePushDeliveryEventsToJson$lambda$0();
            case 25:
                return PushDeliveryDataStoreProvider$Companion.migratePushDeliveryEventsToJson$lambda$5();
            case 26:
                return PushMaxDataStoreProvider$Companion.migratePushMaxStorageToJson$lambda$0();
            case 27:
                return PushMaxDataStoreProvider$Companion.migratePushMaxStorageToJson$lambda$6();
            case 28:
                return SdkMetadataDataStoreProvider$Companion.migrateMetadataToJson$lambda$0();
            default:
                return SdkMetadataDataStoreProvider$Companion.migrateMetadataToJson$lambda$1();
        }
    }
}
