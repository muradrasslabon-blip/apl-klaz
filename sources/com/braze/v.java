package com.braze;

import android.os.Build;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ v(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return Braze.closeSession$lambda$42();
            case 1:
                return Braze.openSession$lambda$38();
            case 2:
                return Braze.openSession$lambda$39();
            case 3:
                return Braze.requestContentCardsRefresh$lambda$72();
            case 4:
                return Braze.requestContentCardsRefreshFromCache$lambda$76();
            case 5:
                return Braze.subscribeToBannersUpdates$lambda$115();
            case 6:
                return Braze.requestImmediateDataFlush$lambda$99();
            case 7:
                return Braze.performPushDeliveryFlush$lambda$197();
            case 8:
                return Braze.subscribeToNewInAppMessages$lambda$102();
            case 9:
                return Braze.subscribeToContentCardsUpdates$lambda$106$lambda$105();
            case 10:
                return Braze.subscribeToBannersUpdates$lambda$114$lambda$113();
            case 11:
                return Braze.changeUser$lambda$137$lambda$131();
            case 12:
                return Braze.subscribeToChangeUserEvents$lambda$121();
            case 13:
                return Braze.subscribeToChangeUserEvents$lambda$124();
            case 14:
                return Braze.applyPendingRuntimeConfiguration$lambda$188$lambda$185();
            case 15:
                return Braze.applyPendingRuntimeConfiguration$lambda$188$lambda$186();
            case 16:
                return Braze._init_$lambda$0();
            case 17:
                return Braze.requestContentCardsRefresh$lambda$75$lambda$73();
            case 18:
                return Braze.requestContentCardsRefresh$lambda$75$lambda$74();
            case 19:
                return Braze.publishError$lambda$205();
            case 20:
                return Braze.lambda$27$lambda$4();
            case 21:
                String str = Build.MODEL;
                return Braze.lambda$2$lambda$1(Build.MODEL);
            case 22:
                return Braze.lambda$27$lambda$14();
            case 23:
                return Braze.lambda$27$lambda$15();
            case 24:
                return Braze.lambda$27$lambda$17();
            case 25:
                return Braze.lambda$27$lambda$18();
            case 26:
                return Braze.lambda$27$lambda$19();
            case 27:
                return Braze.lambda$27$lambda$20();
            case 28:
                return Braze.lambda$27$lambda$21();
            default:
                return Braze.lambda$27$lambda$22();
        }
    }
}
