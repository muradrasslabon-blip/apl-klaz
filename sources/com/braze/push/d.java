package com.braze.push;

import com.braze.push.BrazeNotificationStyleFactory;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ d(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return BrazeNotificationStyleFactory.Companion.getBigPictureNotificationStyle$lambda$19();
            case 1:
                return BrazeNotificationStyleFactory.Companion.getBigPictureNotificationStyle$lambda$20();
            case 2:
                return BrazeNotificationStyleFactory.Companion.getConversationalPushStyle$lambda$21();
            case 3:
                return BrazeNotificationUtils.wakeScreenIfAppropriate$lambda$24();
            case 4:
                return BrazeNotificationUtils.wakeScreenIfAppropriate$lambda$26();
            case 5:
                return BrazeNotificationUtils.sendNotificationOpenedBroadcast$lambda$73();
            case 6:
                return BrazeNotificationUtils.refreshFeatureFlagsIfAppropriate$lambda$11();
            case 7:
                return BrazeNotificationUtils.refreshFeatureFlagsIfAppropriate$lambda$12();
            case 8:
                return BrazeNotificationUtils.handlePushStoryPageClicked$lambda$71();
            case 9:
                return BrazeNotificationUtils.refreshBannersIfAppropriate$lambda$13();
            case 10:
                return BrazeNotificationUtils.refreshBannersIfAppropriate$lambda$14();
            case 11:
                return BrazeNotificationUtils.sendPushMessageReceivedBroadcast$lambda$10();
            case 12:
                return BrazeNotificationUtils.cancelNotification$lambda$64();
            case 13:
                return BrazeNotificationUtils.routeUserWithNotificationOpenedIntent$lambda$4();
            case 14:
                return BrazeNotificationUtils.handleNotificationDeleted$lambda$2();
            case 15:
                return BrazeNotificationUtils.getValidNotificationChannel$lambda$74();
            case 16:
                return BrazeNotificationUtils.getValidNotificationChannel$lambda$77();
            case 17:
                return BrazeNotificationUtils.setDeleteIntent$lambda$34();
            case 18:
                return BrazeNotificationUtils.setContentIfPresent$lambda$31();
            case 19:
                return BrazeNotificationUtils.setSmallIcon$lambda$35();
            case 20:
                return BrazeNotificationUtils.setSmallIcon$lambda$36();
            case 21:
                return BrazeNotificationUtils.handleNotificationDeleted$lambda$3();
            case 22:
                return BrazeNotificationUtils.setSetShowWhen$lambda$37();
            case 23:
                return BrazeNotificationUtils.setSoundIfPresentAndSupported$lambda$45();
            case 24:
                return BrazeNotificationUtils.setSoundIfPresentAndSupported$lambda$46();
            case 25:
                return BrazeNotificationUtils.setNotificationBadgeNumberIfPresent$lambda$69();
            case 26:
                return BrazeNotificationUtils.setPriorityIfPresentAndSupported$lambda$49();
            case 27:
                return BrazeNotificationUtils.setCategoryIfPresentAndSupported$lambda$53();
            case 28:
                return BrazeNotificationUtils.setCategoryIfPresentAndSupported$lambda$54();
            default:
                return BrazeNotificationUtils.setVisibilityIfPresentAndSupported$lambda$55();
        }
    }
}
