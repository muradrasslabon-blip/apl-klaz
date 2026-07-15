package com.braze;

import android.content.Intent;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Intent b;
    public final /* synthetic */ Braze c;

    public /* synthetic */ d(Intent intent, Braze braze, int i) {
        this.a = i;
        this.b = intent;
        this.c = braze;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Braze braze = this.c;
        Intent intent = this.b;
        switch (i) {
            case 0:
                return Braze.logPushNotificationOpened$lambda$62(intent, braze);
            default:
                return Braze.handleInAppMessageTestPush$lambda$180(intent, braze);
        }
    }
}
