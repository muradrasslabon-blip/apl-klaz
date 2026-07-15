package com.adyen.checkout.voucher.internal.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.adyen.checkout.ui.core.internal.ui.k;
import com.adyen.checkout.ui.core.internal.ui.l;
import com.adyen.checkout.ui.core.internal.ui.x;
import com.adyen.checkout.voucher.internal.ui.view.FullVoucherView;
import com.adyen.checkout.voucher.internal.ui.view.SimpleVoucherView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements x {
    public static final c a = new c();

    @Override // com.adyen.checkout.ui.core.internal.ui.x
    public final k a(l lVar, LayoutInflater layoutInflater) {
        return com.adyen.checkout.components.core.internal.util.a.B(this, lVar, layoutInflater);
    }

    @Override // com.adyen.checkout.ui.core.internal.ui.x
    public final k b(l lVar, Context context) {
        lVar.getClass();
        int i = 0;
        int i2 = 6;
        AttributeSet attributeSet = null;
        if (lVar == b.SIMPLE_VOUCHER) {
            return new SimpleVoucherView(context, attributeSet, i2, i);
        }
        if (lVar == b.FULL_VOUCHER) {
            return new FullVoucherView(context, attributeSet, i2, i);
        }
        com.google.gson.internal.b.n("Unsupported view type");
        return null;
    }
}
