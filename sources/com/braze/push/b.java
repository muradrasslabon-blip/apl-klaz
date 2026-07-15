package com.braze.push;

import android.os.Bundle;
import com.braze.push.BrazePushReceiver;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Bundle b;

    public /* synthetic */ b(Bundle bundle, int i) {
        this.a = i;
        this.b = bundle;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Bundle bundle = this.b;
        switch (i) {
            case 0:
                return BrazeNotificationActionUtils.addNotificationAction$lambda$10(bundle);
            default:
                return BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$13(bundle);
        }
    }
}
