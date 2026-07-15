package com.braze;

import com.braze.Braze;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y0 implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ y0(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return Braze.Companion.enableSdk$lambda$28();
            case 1:
                return Braze.Companion.enableSdk$lambda$29();
            case 2:
                return Braze.Companion.disableDelayedInitialization$lambda$30();
            case 3:
                return Braze.Companion.disableDelayedInitialization$lambda$31();
            case 4:
                return Braze.Companion.disableSdk$lambda$25();
            case 5:
                return Braze.Companion.disableSdk$lambda$26();
            case 6:
                return Braze.Companion.shouldAllowSingletonInitialization$lambda$45();
            case 7:
                return Braze.Companion.disableSdk$lambda$27();
            case 8:
                return Braze.Companion.stopInstance$lambda$48();
            case 9:
                return Braze.Companion.stopInstance$lambda$51$lambda$49();
            case 10:
                return Braze.Companion.stopInstance$lambda$51$lambda$50();
            case 11:
                return Braze.Companion.stopInstance$lambda$52();
            case 12:
                return Braze.Companion.shouldAllowSingletonInitialization$lambda$46();
            case 13:
                return Braze.Companion.enableMockNetworkRequestsAndDropEventsMode$lambda$23$lambda$21();
            case 14:
                return Braze.Companion.enableMockNetworkRequestsAndDropEventsMode$lambda$23$lambda$22();
            case 15:
                return Braze.Companion.enableMockNetworkRequestsAndDropEventsMode$lambda$24();
            case 16:
                return Braze.Companion._get_isDelayedInitializationEnabled_$lambda$5();
            case 17:
                return Braze.Companion._get_isDelayedInitializationEnabled_$lambda$6();
            case 18:
                return Braze.Companion._get_isDisabled_$lambda$2();
            case 19:
                return BrazeActivityLifecycleCallbackListener.onActivityResumed$lambda$6();
            case 20:
                return BrazeActivityLifecycleCallbackListener.shouldHandleLifecycleMethodsInActivity$lambda$11();
            case 21:
                return BrazeBootReceiver.handleIncomingIntent$lambda$2();
            case 22:
                return BrazeUser.setPhoneNumber$lambda$33();
            case 23:
                return BrazeUser.addToSubscriptionGroup$lambda$27();
            case 24:
                return BrazeUser.setCountry$lambda$19();
            case 25:
                return BrazeUser.setLocationCustomAttribute$lambda$63();
            case 26:
                return BrazeUser.setLanguage$lambda$23();
            case 27:
                return BrazeUser.setFirstName$lambda$8();
            case 28:
                return BrazeUser.addToCustomAttributeArray$lambda$51();
            default:
                return BrazeUser.setLastName$lambda$10();
        }
    }
}
