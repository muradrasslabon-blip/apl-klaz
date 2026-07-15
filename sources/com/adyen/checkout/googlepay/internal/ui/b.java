package com.adyen.checkout.googlepay.internal.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.adyen.checkout.ui.core.internal.ui.j;
import com.adyen.checkout.ui.core.internal.ui.k;
import com.adyen.checkout.ui.core.internal.ui.l;
import com.adyen.checkout.ui.core.internal.ui.view.PayButton;
import com.adyen.checkout.ui.core.internal.ui.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements j, x {
    @Override // com.adyen.checkout.ui.core.internal.ui.x
    public k a(l lVar, LayoutInflater layoutInflater) {
        lVar.getClass();
        layoutInflater.getClass();
        if (lVar.equals(c.a)) {
            return new GooglePayView(layoutInflater, (AttributeSet) null, 0);
        }
        com.google.gson.internal.b.n("Unsupported view type");
        return null;
    }

    @Override // com.adyen.checkout.ui.core.internal.ui.x
    public k b(l lVar, Context context) {
        lVar.getClass();
        boolean zEquals = lVar.equals(c.a);
        AttributeSet attributeSet = null;
        if (zEquals) {
            return new GooglePayView(context, attributeSet, 6, 0);
        }
        com.google.gson.internal.b.n("Unsupported view type");
        return null;
    }

    @Override // com.adyen.checkout.ui.core.internal.ui.j
    public PayButton h(Context context) {
        return new GooglePayButtonView(context, null, 6, 0);
    }
}
