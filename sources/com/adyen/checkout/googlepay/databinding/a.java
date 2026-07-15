package com.adyen.checkout.googlepay.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.adyen.checkout.googlepay.internal.ui.GooglePayView;
import com.adyen.checkout.ui.core.AdyenComponentView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements androidx.viewbinding.a {
    public final /* synthetic */ int a;
    public final ViewGroup b;
    public final View c;
    public final View d;

    public /* synthetic */ a(ViewGroup viewGroup, View view, View view2, int i) {
        this.a = i;
        this.b = viewGroup;
        this.c = view;
        this.d = view2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i = this.a;
        ViewGroup viewGroup = this.b;
        switch (i) {
            case 0:
                return (GooglePayView) viewGroup;
            case 1:
                return (AdyenComponentView) viewGroup;
            case 2:
                return (CoordinatorLayout) viewGroup;
            case 3:
                return (LinearLayout) viewGroup;
            case 4:
                return (ConstraintLayout) viewGroup;
            case 5:
                return (CardView) viewGroup;
            default:
                return (LinearLayout) viewGroup;
        }
    }
}
