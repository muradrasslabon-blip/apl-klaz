package com.braze.models.push;

import android.os.Bundle;
import com.braze.models.push.BrazeNotificationPayload;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ b(int i, Bundle bundle, String str) {
        this.a = i;
        this.b = str;
        this.c = bundle;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Bundle bundle = this.c;
        String str = this.b;
        switch (i) {
            case 0:
                return BrazeNotificationPayload.Companion.parseObjectAsInteger$lambda$5(str, bundle);
            case 1:
                return BrazeNotificationPayload.Companion.parseStringAsLong$lambda$7(str, bundle);
            case 2:
                return BrazeNotificationPayload.Companion.parseStringAsColorInt$lambda$13(str, bundle);
            case 3:
                return BrazeNotificationPayload.Companion.parseLong$lambda$10(str, bundle);
            case 4:
                return BrazeNotificationPayload.Companion.parseString$lambda$11(str, bundle);
            case 5:
                return BrazeNotificationPayload.Companion.parseStringAsBoolean$lambda$9(str, bundle);
            case 6:
                return BrazeNotificationPayload.Companion.parseNonBlankString$lambda$14(str, bundle);
            default:
                return BrazeNotificationPayload.Companion.parseStringAsInteger$lambda$3(str, bundle);
        }
    }
}
