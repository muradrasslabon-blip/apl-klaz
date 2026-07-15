package com.braze;

import com.braze.models.outgoing.BrazeProperties;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ BrazeProperties c;

    public /* synthetic */ p0(String str, BrazeProperties brazeProperties, int i) {
        this.a = i;
        this.b = str;
        this.c = brazeProperties;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        BrazeProperties brazeProperties = this.c;
        String str = this.b;
        switch (i) {
            case 0:
                return Braze.logCustomEvent$lambda$50$lambda$45(str, brazeProperties);
            case 1:
                return Braze.logCustomEvent$lambda$50$lambda$48(str, brazeProperties);
            default:
                return com.braze.models.outgoing.event.a.b(str, brazeProperties);
        }
    }
}
