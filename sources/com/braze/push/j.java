package com.braze.push;

import com.braze.push.BrazePushReceiver;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ j(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$24();
            case 1:
                return BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$26();
            case 2:
                return NotificationTrampolineActivity.onResume$lambda$1();
            case 3:
                return NotificationTrampolineActivity.onResume$lambda$2();
            case 4:
                return NotificationTrampolineActivity.onResume$lambda$5();
            case 5:
                return NotificationTrampolineActivity.onResume$lambda$6();
            case 6:
                return NotificationTrampolineActivity.onCreate$lambda$0();
            default:
                return NotificationTrampolineActivity.onPause$lambda$7();
        }
    }
}
