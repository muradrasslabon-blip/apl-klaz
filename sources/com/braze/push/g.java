package com.braze.push;

import android.content.Intent;
import com.braze.push.BrazePushReceiver;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Intent b;

    public /* synthetic */ g(int i, Intent intent) {
        this.a = i;
        this.b = intent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Intent intent = this.b;
        switch (i) {
            case 0:
                return BrazeNotificationUtils.routeUserWithNotificationOpenedIntent$lambda$7(intent);
            case 1:
                return BrazeNotificationUtils.sendPushActionIntent$lambda$79(intent);
            case 2:
                return BrazePushReceiver.Companion.handleAdmRegistrationEventIfEnabled$lambda$4(intent);
            case 3:
                return BrazePushReceiver.Companion.handlePush$performWork$lambda$0(intent);
            case 4:
                return BrazePushReceiver.Companion.handlePush$performWork$lambda$1(intent);
            default:
                return NotificationTrampolineActivity.onResume$lambda$3(intent);
        }
    }
}
