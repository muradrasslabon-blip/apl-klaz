package com.adyen.checkout.voucher.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.adyen.checkout.voucher.internal.ui.view.SimpleVoucherView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements androidx.viewbinding.a {
    public final SimpleVoucherView a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;

    public b(SimpleVoucherView simpleVoucherView, ImageView imageView, TextView textView, TextView textView2) {
        this.a = simpleVoucherView;
        this.b = imageView;
        this.c = textView;
        this.d = textView2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.a;
    }
}
