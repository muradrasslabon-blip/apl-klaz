package com.braze.managers;

import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Integer b;

    public /* synthetic */ l1(Integer num, int i) {
        this.a = i;
        this.b = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Integer num = this.b;
        switch (i) {
            case 0:
                return g0.b(num);
            default:
                return BrazeInAppMessageManager.resetAfterInAppMessageClose$lambda$36(num);
        }
    }
}
