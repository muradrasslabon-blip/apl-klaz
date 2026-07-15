package com.braze.push;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Integer b;

    public /* synthetic */ e(Integer num, int i) {
        this.a = i;
        this.b = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Integer num = this.b;
        switch (i) {
            case 0:
                return BrazeNotificationUtils.getNotificationId$lambda$16(num);
            case 1:
                return BrazeNotificationUtils.getNotificationPriority$lambda$21$lambda$20(num);
            default:
                return BrazeNotificationUtils.setVisibilityIfPresentAndSupported$lambda$56(num);
        }
    }
}
