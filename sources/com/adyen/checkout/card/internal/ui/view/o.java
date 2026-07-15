package com.adyen.checkout.card.internal.ui.view;

import kotlin.c0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends kotlin.jvm.internal.p implements Function1 {
    public final /* synthetic */ boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(boolean z) {
        super(1);
        this.b = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        com.adyen.checkout.card.internal.ui.model.h hVar = (com.adyen.checkout.card.internal.ui.model.h) obj;
        hVar.getClass();
        hVar.j = this.b;
        return c0.a;
    }
}
