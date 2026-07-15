package com.braze;

import com.braze.BrazeActivityLifecycleCallbackListener;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a1 implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ a1(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return BrazeActivityLifecycleCallbackListener.AnonymousClass2.invokeSuspend$lambda$0();
            case 1:
                return Braze.subscribeToBannersUpdates$lambda$112();
            case 2:
                return Braze.verifyProperSdkSetup$lambda$208();
            case 3:
                return Braze.verifyProperSdkSetup$lambda$209();
            case 4:
                return Braze.validateAndStorePushId$lambda$201();
            case 5:
                return Braze.isEphemeralEventKey$lambda$210();
            case 6:
                return Braze.logPushNotificationActionClicked$lambda$63();
            case 7:
                return Braze.logPushMaxCampaign$lambda$199();
            case 8:
                return Braze.logPurchase$lambda$54$lambda$52();
            case 9:
                return Braze.logPurchase$lambda$54$lambda$53();
            case 10:
                return Braze.getCurrentUser$lambda$138();
            case 11:
                return Braze.logPushNotificationOpened$lambda$62$lambda$59();
            case 12:
                return Braze.logPushNotificationOpened$lambda$62$lambda$61();
            case 13:
                return Braze.logPushStoryPageClicked$lambda$71$lambda$69();
            case 14:
                return Braze.getConfigurationProviderSafe$lambda$216();
            case 15:
                return Braze.logPushStoryPageClicked$lambda$71$lambda$70();
            case 16:
                return Braze._set_registeredPushToken_$lambda$36$lambda$34();
            case 17:
                return Braze.logPushNotificationActionClicked$lambda$67$lambda$66();
            case 18:
                return Braze.logPushNotificationActionClicked$lambda$67$lambda$65();
            case 19:
                return Braze.logPushNotificationActionClicked$lambda$67$lambda$64();
            case 20:
                return Braze.handleInternalBannerRefresh$lambda$181();
            case 21:
                return Braze.refreshFeatureFlags$lambda$78();
            case 22:
                return Braze.schedulePushDelivery$lambda$195();
            case 23:
                return Braze.refreshFeatureFlags$lambda$80$lambda$79();
            case 24:
                return Braze.requestBannersRefresh$lambda$85();
            case 25:
                return Braze.subscribeToContentCardsUpdates$lambda$104();
            case 26:
                return Braze.requestBannersRefresh$lambda$94$lambda$93();
            case 27:
                return Braze.safeCallFlushDelayedInitPushAnalyticsQueue$lambda$212();
            case 28:
                return Braze.subscribeToContentCardsUpdates$lambda$107();
            default:
                return Braze.closeSession$lambda$41();
        }
    }
}
