package com.braze;

import com.braze.enums.NotificationSubscriptionType;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NotificationSubscriptionType b;

    public /* synthetic */ g1(NotificationSubscriptionType notificationSubscriptionType, int i) {
        this.a = i;
        this.b = notificationSubscriptionType;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        NotificationSubscriptionType notificationSubscriptionType = this.b;
        switch (i) {
            case 0:
                return BrazeUser.setEmailNotificationSubscriptionType$lambda$25(notificationSubscriptionType);
            default:
                return BrazeUser.setPushNotificationSubscriptionType$lambda$26(notificationSubscriptionType);
        }
    }
}
