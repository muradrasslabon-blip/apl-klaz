package com.braze.push;

import com.braze.push.BrazePushReceiver;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ h(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return BrazeNotificationUtils.handleNotificationOpened$lambda$0();
            case 1:
                return BrazeNotificationUtils.setTickerIfPresent$lambda$32();
            case 2:
                return BrazeNotificationUtils.setSummaryTextIfPresentAndSupported$lambda$47();
            case 3:
                return BrazeNotificationUtils.setSummaryTextIfPresentAndSupported$lambda$48();
            case 4:
                return BrazeNotificationUtils.setAccentColorIfPresentAndSupported$lambda$50();
            case 5:
                return BrazeNotificationUtils.setAccentColorIfPresentAndSupported$lambda$52$lambda$51();
            case 6:
                return BrazeNotificationUtils.setContentIntentIfPresent$lambda$33();
            case 7:
                return BrazeNotificationUtils.setTitleIfPresent$lambda$30();
            case 8:
                return BrazeNotificationUtils.setLargeIconIfPresentAndSupported$lambda$38();
            case 9:
                return BrazeNotificationUtils.setLargeIconIfPresentAndSupported$lambda$39();
            case 10:
                return BrazeNotificationUtils.handleNotificationOpened$lambda$1();
            case 11:
                return BrazeNotificationUtils.setLargeIconIfPresentAndSupported$lambda$41();
            case 12:
                return BrazeNotificationUtils.setLargeIconIfPresentAndSupported$lambda$42();
            case 13:
                return BrazeNotificationUtils.setLargeIconIfPresentAndSupported$lambda$43();
            case 14:
                return BrazeNotificationUtils.setLargeIconIfPresentAndSupported$lambda$44();
            case 15:
                return BrazeNotificationUtils.getOrCreateNotificationChannelId$lambda$68();
            case 16:
                return BrazeNotificationUtils.handleCancelNotificationAction$lambda$62();
            case 17:
                return BrazeNotificationUtils.wakeScreenIfAppropriate$lambda$22();
            case 18:
                return BrazeNotificationUtils.wakeScreenIfAppropriate$lambda$23();
            case 19:
                return BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$14();
            case 20:
                return BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$17();
            case 21:
                return BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$18();
            case 22:
                return BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$19();
            case 23:
                return BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$20();
            case 24:
                return BrazePushReceiver.Companion.handleAdmRegistrationEventIfEnabled$lambda$5();
            case 25:
                return BrazePushReceiver.Companion.handleAdmRegistrationEventIfEnabled$lambda$6();
            case 26:
                return BrazePushReceiver.Companion.handleAdmRegistrationIntent$lambda$10();
            case 27:
                return BrazePushReceiver.Companion.handlePush$performWork$lambda$2();
            case 28:
                return BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$11();
            default:
                return BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$22();
        }
    }
}
