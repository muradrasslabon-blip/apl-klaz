package com.adyen.checkout.ui.core.internal.ui.view;

import kotlin.c0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.p implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ com.adyen.checkout.ui.core.internal.ui.model.a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(com.adyen.checkout.ui.core.internal.ui.model.a aVar, int i) {
        super(1);
        this.b = i;
        this.c = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.b;
        c0 c0Var = c0.a;
        com.adyen.checkout.ui.core.internal.ui.model.a aVar = this.c;
        switch (i) {
            case 0:
                com.adyen.checkout.components.core.internal.ui.model.a aVar2 = (com.adyen.checkout.components.core.internal.ui.model.a) obj;
                aVar2.getClass();
                aVar2.c = "";
                aVar2.g = aVar.c;
                aVar2.h = aVar.b;
                break;
            default:
                com.adyen.checkout.components.core.internal.ui.model.a aVar3 = (com.adyen.checkout.components.core.internal.ui.model.a) obj;
                aVar3.getClass();
                aVar3.c = aVar.c;
                break;
        }
        return c0Var;
    }
}
