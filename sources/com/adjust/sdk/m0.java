package com.adjust.sdk;

import com.adyen.checkout.components.core.action.SdkAction;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AttributionHandler b;

    public /* synthetic */ m0(AttributionHandler attributionHandler, int i) {
        this.a = i;
        this.b = attributionHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        AttributionHandler attributionHandler = this.b;
        switch (i) {
            case 0:
                attributionHandler.sendAttributionRequest();
                break;
            case 1:
                attributionHandler.lastInitiatedBy = SdkAction.ACTION_TYPE;
                attributionHandler.getAttributionI(0L);
                break;
            default:
                attributionHandler.sendAttributionRequestI();
                break;
        }
    }
}
