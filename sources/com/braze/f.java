package com.braze;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ f(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        String str = this.b;
        switch (i) {
            case 0:
                return Braze.logPushNotificationOpened$lambda$62$lambda$60(str);
            case 1:
                return Braze._set_registeredPushToken_$lambda$36$lambda$33(str);
            case 2:
                return Braze._set_registeredPushToken_$lambda$36$lambda$35(str);
            case 3:
                return Braze.changeUser$lambda$130(str);
            case 4:
                return Braze.logBannerImpression$lambda$96(str);
            case 5:
                return Braze.getBanner$lambda$95(str);
            case 6:
                return Braze.changeUser$lambda$137$lambda$132(str);
            case 7:
                return Braze.changeUser$lambda$137$lambda$133(str);
            case 8:
                return Braze.changeUser$lambda$137$lambda$134(str);
            case 9:
                return Braze.changeUser$lambda$137$lambda$136(str);
            case 10:
                return Braze.logBannerClick$lambda$97(str);
            case 11:
                return Braze.logPurchase$lambda$51(str);
            case 12:
                return Braze.logPushDelivery$lambda$193(str);
            case 13:
                return Braze._set_registeredPushToken_$lambda$32(str);
            case 14:
                return Braze.verifyProperSdkSetup$lambda$207(str);
            case 15:
                return Braze.logCustomEvent$lambda$44(str);
            case 16:
                return BrazeUser.removeFromCustomAttributeArray$lambda$54(str);
            case 17:
                return BrazeUser.addToSubscriptionGroup$lambda$29(str);
            case 18:
                return BrazeUser.setCountry$lambda$20(str);
            case 19:
                return BrazeUser.setCustomUserAttribute$lambda$47(str);
            case 20:
                return BrazeUser.setPhoneNumber$lambda$36$lambda$35(str);
            case 21:
                return BrazeUser.setCustomUserAttribute$lambda$48(str);
            case 22:
                return BrazeUser.setCustomUserAttribute$lambda$44(str);
            case 23:
                return BrazeUser.setLanguage$lambda$24(str);
            case 24:
                return BrazeUser.setFirstName$lambda$9(str);
            case 25:
                return BrazeUser.setPhoneNumber$lambda$37(str);
            case 26:
                return BrazeUser.addToCustomAttributeArray$lambda$52(str);
            case 27:
                return BrazeUser.setLastName$lambda$11(str);
            case 28:
                return BrazeUser.setHomeCity$lambda$22(str);
            default:
                return BrazeUser.setCustomUserAttribute$lambda$43(str);
        }
    }
}
