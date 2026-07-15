package com.braze;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Braze b;
    public final /* synthetic */ String c;

    public /* synthetic */ e(Braze braze, String str, int i) {
        this.a = i;
        this.b = braze;
        this.c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        String str = this.c;
        Braze braze = this.b;
        switch (i) {
            case 0:
                return Braze.logPushMaxCampaign$lambda$200(braze, str);
            default:
                return Braze._set_registeredPushToken_$lambda$36(braze, str);
        }
    }
}
