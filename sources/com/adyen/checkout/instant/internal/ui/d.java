package com.adyen.checkout.instant.internal.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.adyen.checkout.ui.core.internal.ui.k;
import com.adyen.checkout.ui.core.internal.ui.l;
import com.adyen.checkout.ui.core.internal.ui.view.ProcessingPaymentView;
import com.adyen.checkout.ui.core.internal.ui.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements x {
    @Override // com.adyen.checkout.ui.core.internal.ui.x
    public final k a(l lVar, LayoutInflater layoutInflater) {
        return com.adyen.checkout.components.core.internal.util.a.B(this, lVar, layoutInflater);
    }

    @Override // com.adyen.checkout.ui.core.internal.ui.x
    public final k b(l lVar, Context context) {
        lVar.getClass();
        boolean zEquals = lVar.equals(e.a);
        AttributeSet attributeSet = null;
        if (zEquals) {
            return new ProcessingPaymentView(context, attributeSet, 6, 0);
        }
        com.google.gson.internal.b.n("Unsupported view type");
        return null;
    }
}
