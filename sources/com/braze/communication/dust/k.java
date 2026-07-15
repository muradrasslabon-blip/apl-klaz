package com.braze.communication.dust;

import com.braze.support.BrazeImageUtils;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Exception b;

    public /* synthetic */ k(int i, Exception exc) {
        this.a = i;
        this.b = exc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Exception exc = this.b;
        switch (i) {
            case 0:
                return d.a(exc);
            case 1:
                return com.braze.managers.b.a(exc);
            default:
                return BrazeImageUtils.getLocalBitmap$lambda$15(exc);
        }
    }
}
