package com.braze.ui.inappmessage;

import com.braze.models.inappmessage.IInAppMessage;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ IInAppMessage b;

    public /* synthetic */ c(IInAppMessage iInAppMessage, int i) {
        this.a = i;
        this.b = iInAppMessage;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        IInAppMessage iInAppMessage = this.b;
        switch (i) {
            case 0:
                return BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$33(iInAppMessage);
            case 1:
                return BrazeInAppMessageManager.displayInAppMessage$lambda$37(iInAppMessage);
            case 2:
                return BrazeInAppMessageManager.displayInAppMessage$lambda$52(iInAppMessage);
            default:
                return InAppMessageManagerBase.getDefaultInAppMessageViewFactory$lambda$1(iInAppMessage);
        }
    }
}
