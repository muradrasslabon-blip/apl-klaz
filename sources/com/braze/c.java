package com.braze;

import android.content.Intent;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Intent b;

    public /* synthetic */ c(int i, Intent intent) {
        this.a = i;
        this.b = intent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Intent intent = this.b;
        switch (i) {
            case 0:
                return Braze.logPushNotificationOpened$lambda$58(intent);
            case 1:
                return BrazeBootReceiver.onReceive$lambda$0(intent);
            case 2:
                return BrazeBootReceiver.handleIncomingIntent$lambda$1(intent);
            case 3:
                return BrazeBootReceiver.handleIncomingIntent$lambda$3(intent);
            default:
                return BrazeFlushPushDeliveryReceiver.onReceive$lambda$0(intent);
        }
    }
}
