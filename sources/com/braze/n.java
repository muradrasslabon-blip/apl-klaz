package com.braze;

import com.braze.push.BrazeNotificationUtils;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ n(int i, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return Braze.setGoogleAdvertisingId$lambda$154(this.b, this.c);
            case 1:
                return Braze.setGoogleAdvertisingId$lambda$156$lambda$155(this.b, this.c);
            default:
                return BrazeNotificationUtils.routeUserWithNotificationOpenedIntent$lambda$8(this.b, this.c);
        }
    }
}
