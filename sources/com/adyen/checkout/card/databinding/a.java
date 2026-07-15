package com.adyen.checkout.card.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import androidx.compose.ui.platform.ComposeView;
import com.adyen.checkout.googlepay.internal.ui.GooglePayButtonView;
import com.adyen.checkout.ui.core.internal.ui.view.DefaultPayButton;
import com.adyen.checkout.ui.core.internal.ui.view.ProcessingPaymentView;
import com.airbnb.lottie.LottieAnimationView;
import com.braze.models.r;
import com.ebay.kleinanzeigen.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.chip.Chip;
import ebk.design.android.custom_views.LoadingMaterialButton;
import ebk.ui.base.compose.e;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements androidx.viewbinding.a {
    public final /* synthetic */ int a;
    public final View b;
    public final View c;

    public /* synthetic */ a(View view, View view2, int i) {
        this.a = i;
        this.b = view;
        this.c = view2;
    }

    public static a a(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        ProgressBar progressBar = (ProgressBar) e.v(R.id.progress_bar, view);
        if (progressBar != null) {
            return new a(relativeLayout, progressBar, 6);
        }
        r.c("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.progress_bar)));
        return null;
    }

    public static a b(View view) {
        AppBarLayout appBarLayout = (AppBarLayout) view;
        MaterialToolbar materialToolbar = (MaterialToolbar) e.v(R.id.toolbar, view);
        if (materialToolbar != null) {
            return new a(appBarLayout, materialToolbar, 10);
        }
        r.c("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.toolbar)));
        return null;
    }

    public static a c(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ka_list_item_select_filter_param_srp, viewGroup, false);
        if (viewInflate != null) {
            ComposeView composeView = (ComposeView) viewInflate;
            return new a(composeView, composeView, 8);
        }
        r.c("rootView");
        return null;
    }

    public static a d(LayoutInflater layoutInflater, LoadingMaterialButton loadingMaterialButton) {
        layoutInflater.inflate(R.layout.custom_view_loading_button, loadingMaterialButton);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) e.v(R.id.custom_view_loading_button_animation, loadingMaterialButton);
        if (lottieAnimationView != null) {
            return new a(loadingMaterialButton, lottieAnimationView, 9);
        }
        r.c("Missing required view with ID: ".concat(loadingMaterialButton.getResources().getResourceName(R.id.custom_view_loading_button_animation)));
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i = this.a;
        View view = this.b;
        switch (i) {
            case 0:
                return (FrameLayout) view;
            case 1:
                return (LinearLayout) view;
            case 2:
                return (GooglePayButtonView) view;
            case 3:
                return (DefaultPayButton) view;
            case 4:
                return (ProcessingPaymentView) view;
            case 5:
                return (Chip) view;
            case 6:
                return (RelativeLayout) view;
            case 7:
                return (RadioButton) view;
            case 8:
                return (ComposeView) view;
            case 9:
                return (LoadingMaterialButton) view;
            default:
                return (AppBarLayout) view;
        }
    }
}
