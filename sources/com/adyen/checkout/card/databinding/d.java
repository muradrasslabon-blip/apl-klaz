package com.adyen.checkout.card.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.adyen.checkout.card.internal.ui.view.StoredCardView;
import com.adyen.checkout.qrcode.internal.ui.view.FullQRCodeView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements androidx.viewbinding.a {
    public final /* synthetic */ int a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final View f;
    public final View g;
    public final View h;
    public final View i;

    public /* synthetic */ d(ViewGroup viewGroup, View view, View view2, View view3, View view4, View view5, View view6, View view7, int i) {
        this.a = i;
        this.b = viewGroup;
        this.c = view;
        this.d = view2;
        this.e = view3;
        this.f = view4;
        this.g = view5;
        this.h = view6;
        this.i = view7;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i = this.a;
        ViewGroup viewGroup = this.b;
        switch (i) {
            case 0:
                return (StoredCardView) viewGroup;
            case 1:
                return (FullQRCodeView) viewGroup;
            default:
                return (RelativeLayout) viewGroup;
        }
    }
}
