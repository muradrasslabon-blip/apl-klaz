package com.adyen.checkout.sessions.core.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends kotlin.jvm.internal.p implements Function0 {
    public static final t c;
    public static final t d;
    public final /* synthetic */ int b;

    static {
        int i = 0;
        c = new t(i, 0);
        d = new t(i, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(int i, int i2) {
        super(i);
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        switch (this.b) {
            case 0:
                return d.a;
            default:
                return k.a;
        }
    }
}
