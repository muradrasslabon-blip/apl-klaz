package com.tapadoo.alerter;

import com.ebay.kleinanzeigen.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends p implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(e eVar, int i) {
        super(0);
        this.b = i;
        this.c = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.b;
        e eVar = this.c;
        switch (i) {
            case 0:
                return eVar.findViewById(R.id.vAlertContentContainer);
            default:
                return Integer.valueOf((eVar.getPhysicalScreenHeight() - eVar.getUsableScreenHeight()) - eVar.getCutoutsHeight());
        }
    }
}
