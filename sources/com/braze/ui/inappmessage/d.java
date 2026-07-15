package com.braze.ui.inappmessage;

import com.braze.events.BrazeUserChangeEvent;
import com.braze.events.IEventSubscriber;
import com.braze.events.InAppMessageEvent;
import com.braze.events.SdkDataWipeEvent;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements IEventSubscriber {
    public final /* synthetic */ int a;
    public final /* synthetic */ BrazeInAppMessageManager b;

    public /* synthetic */ d(BrazeInAppMessageManager brazeInAppMessageManager, int i) {
        this.a = i;
        this.b = brazeInAppMessageManager;
    }

    @Override // com.braze.events.IEventSubscriber
    public final void trigger(Object obj) {
        int i = this.a;
        BrazeInAppMessageManager brazeInAppMessageManager = this.b;
        switch (i) {
            case 0:
                BrazeInAppMessageManager.ensureSubscribedToInAppMessageEvents$lambda$5(brazeInAppMessageManager, (SdkDataWipeEvent) obj);
                break;
            case 1:
                BrazeInAppMessageManager.createBrazeUserChangeEventSubscriber$lambda$57(brazeInAppMessageManager, (BrazeUserChangeEvent) obj);
                break;
            default:
                BrazeInAppMessageManager.createInAppMessageEventSubscriber$lambda$53(brazeInAppMessageManager, (InAppMessageEvent) obj);
                break;
        }
    }
}
