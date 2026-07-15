package com.braze;

import com.braze.events.InAppMessageEvent;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Braze b;
    public final /* synthetic */ InAppMessageEvent c;

    public /* synthetic */ u0(Braze braze, InAppMessageEvent inAppMessageEvent, int i) {
        this.a = i;
        this.b = braze;
        this.c = inAppMessageEvent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        InAppMessageEvent inAppMessageEvent = this.c;
        Braze braze = this.b;
        switch (i) {
            case 0:
                return Braze.reenqueueInAppMessage$lambda$192(braze, inAppMessageEvent);
            default:
                return Braze.retryInAppMessage$lambda$190(braze, inAppMessageEvent);
        }
    }
}
