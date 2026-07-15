package com.braze;

import com.braze.Braze;
import com.braze.configuration.BrazeConfig;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BrazeConfig b;

    public /* synthetic */ o0(BrazeConfig brazeConfig, int i) {
        this.a = i;
        this.b = brazeConfig;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        BrazeConfig brazeConfig = this.b;
        switch (i) {
            case 0:
                return Braze.applyPendingRuntimeConfiguration$lambda$188$lambda$187(brazeConfig);
            default:
                return Braze.Companion.configure$lambda$15(brazeConfig);
        }
    }
}
