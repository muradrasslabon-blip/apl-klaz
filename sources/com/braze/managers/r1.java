package com.braze.managers;

import com.braze.events.BrazeUserChangeEvent;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BrazeUserChangeEvent b;

    public /* synthetic */ r1(BrazeUserChangeEvent brazeUserChangeEvent, int i) {
        this.a = i;
        this.b = brazeUserChangeEvent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        BrazeUserChangeEvent brazeUserChangeEvent = this.b;
        switch (i) {
            case 0:
                return j.a(brazeUserChangeEvent);
            case 1:
                return j.b(brazeUserChangeEvent);
            default:
                return BrazeInAppMessageManager.createBrazeUserChangeEventSubscriber$lambda$57$lambda$54(brazeUserChangeEvent);
        }
    }
}
