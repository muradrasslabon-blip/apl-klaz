package com.braze.push;

import com.braze.models.push.BrazeNotificationPayload;
import com.braze.push.BrazeNotificationFactory;
import com.braze.push.BrazePushReceiver;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BrazeNotificationPayload b;

    public /* synthetic */ c(BrazeNotificationPayload brazeNotificationPayload, int i) {
        this.a = i;
        this.b = brazeNotificationPayload;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        BrazeNotificationPayload brazeNotificationPayload = this.b;
        switch (i) {
            case 0:
                return BrazeNotificationFactory.Companion.populateNotificationBuilder$lambda$0(brazeNotificationPayload);
            case 1:
                return BrazeNotificationUtils.setPublicVersionIfPresentAndSupported$lambda$57(brazeNotificationPayload);
            default:
                return BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$21(brazeNotificationPayload);
        }
    }
}
