package com.braze;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Braze b;

    public /* synthetic */ l(Braze braze, int i) {
        this.a = i;
        this.b = braze;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Braze braze = this.b;
        switch (i) {
            case 0:
                return Braze.handleInternalBannerRefresh$lambda$182(braze);
            case 1:
                return Braze.refreshFeatureFlags$lambda$80(braze);
            case 2:
                return Braze.safeCallFlushDelayedInitPushAnalyticsQueue$lambda$213(braze);
            case 3:
                return Braze.subscribeToContentCardsUpdates$lambda$106(braze);
            case 4:
                return Braze.subscribeToBannersUpdates$lambda$114(braze);
            case 5:
                return Braze.requestContentCardsRefresh$lambda$75(braze);
            case 6:
                return Braze.requestContentCardsRefreshFromCache$lambda$77(braze);
            case 7:
                return Braze.requestImmediateDataFlush$lambda$101(braze);
            case 8:
                return Braze.performPushDeliveryFlush$lambda$198(braze);
            case 9:
                return Braze.subscribeToChangeUserEvents$lambda$123(braze);
            default:
                return Braze.deleteRegisteredGeofenceCache$lambda$184(braze);
        }
    }
}
