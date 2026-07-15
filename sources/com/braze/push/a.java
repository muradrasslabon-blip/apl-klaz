package com.braze.push;

import com.braze.push.BrazeFirebaseMessagingService;
import com.braze.push.BrazeNotificationStyleFactory;
import com.braze.push.BrazePushReceiver;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ a(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        String str = this.b;
        switch (i) {
            case 0:
                return BrazeFirebaseMessagingService.Companion.invokeFallbackFirebaseService$lambda$10(str);
            case 1:
                return BrazeFirebaseMessagingService.Companion.invokeFallbackFirebaseService$lambda$11(str);
            case 2:
                return BrazeFirebaseMessagingService.Companion.invokeFallbackFirebaseService$lambda$13(str);
            case 3:
                return BrazeFirebaseMessagingService.Companion.invokeFallbackFirebaseService$lambda$14(str);
            case 4:
                return BrazeFirebaseMessagingService.Companion.handleBrazeRemoteMessage$lambda$4(str);
            case 5:
                return BrazeFirebaseMessagingService.Companion.handleOnNewToken$lambda$0(str);
            case 6:
                return BrazeFirebaseMessagingService.Companion.handleOnNewToken$lambda$1(str);
            case 7:
                return BrazeFirebaseMessagingService.Companion.handleOnNewToken$lambda$2(str);
            case 8:
                return BrazeFirebaseMessagingService.Companion.invokeFallbackFirebaseService$lambda$9(str);
            case 9:
                return BrazeNotificationActionUtils.addNotificationAction$lambda$8(str);
            case 10:
                return BrazeNotificationActionUtils.addNotificationAction$lambda$9(str);
            case 11:
                return BrazeNotificationStyleFactory.Companion.getBigPictureNotificationStyle$lambda$18(str);
            case 12:
                return BrazeNotificationUtils.handlePushStoryPageClicked$lambda$70(str);
            case 13:
                return BrazeNotificationUtils.routeUserWithNotificationOpenedIntent$lambda$6(str);
            case 14:
                return BrazeNotificationUtils.getValidNotificationChannel$lambda$75(str);
            case 15:
                return BrazeNotificationUtils.getValidNotificationChannel$lambda$76(str);
            case 16:
                return BrazeNotificationUtils.prefetchBitmapsIfNewlyReceivedStoryPush$lambda$29$lambda$28(str);
            case 17:
                return BrazeNotificationUtils.getOrCreateNotificationChannelId$lambda$66(str);
            case 18:
                return BrazeNotificationUtils.getOrCreateNotificationChannelId$lambda$67(str);
            case 19:
                return BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$16$lambda$15(str);
            case 20:
                return BrazePushReceiver.Companion.handleAdmRegistrationIntent$lambda$8(str);
            default:
                return BrazePushReceiver.Companion.handleAdmRegistrationIntent$lambda$9(str);
        }
    }
}
