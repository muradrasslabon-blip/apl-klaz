package com.adyen.checkout.ui.core.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.braze.models.r;
import com.ebay.kleinanzeigen.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import ebk.design.android.custom_views.FloatingStatusBarButton;
import ebk.design.android.custom_views.ParagraphTextView;
import ebk.ui.base.compose.e;
import ebk.ui.payment.status.widgets.TimelineView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements androidx.viewbinding.a {
    public final /* synthetic */ int a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final View f;

    public a(LinearLayout linearLayout, ParagraphTextView paragraphTextView, TextView textView, TimelineView timelineView, View view) {
        this.a = 5;
        this.b = linearLayout;
        this.d = paragraphTextView;
        this.e = textView;
        this.f = timelineView;
        this.c = view;
    }

    public static a a(LayoutInflater layoutInflater, FloatingStatusBarButton floatingStatusBarButton) {
        View viewInflate = layoutInflater.inflate(R.layout.floating_status_bar_button, (ViewGroup) floatingStatusBarButton, false);
        floatingStatusBarButton.addView(viewInflate);
        int i = R.id.chevron_image_view;
        if (((AppCompatImageView) e.v(R.id.chevron_image_view, viewInflate)) != null) {
            MaterialCardView materialCardView = (MaterialCardView) viewInflate;
            i = R.id.status_icon_container;
            FrameLayout frameLayout = (FrameLayout) e.v(R.id.status_icon_container, viewInflate);
            if (frameLayout != null) {
                i = R.id.status_icon_image_view;
                AppCompatImageView appCompatImageView = (AppCompatImageView) e.v(R.id.status_icon_image_view, viewInflate);
                if (appCompatImageView != null) {
                    i = R.id.status_sub_text_text_view;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) e.v(R.id.status_sub_text_text_view, viewInflate);
                    if (appCompatTextView != null) {
                        i = R.id.status_text_container;
                        if (((LinearLayout) e.v(R.id.status_text_container, viewInflate)) != null) {
                            i = R.id.status_text_text_view;
                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) e.v(R.id.status_text_text_view, viewInflate);
                            if (appCompatTextView2 != null) {
                                return new a(materialCardView, frameLayout, appCompatImageView, appCompatTextView, appCompatTextView2, 7);
                            }
                        }
                    }
                }
            }
        }
        r.c("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i = this.a;
        ViewGroup viewGroup = this.b;
        switch (i) {
            case 0:
                return (ConstraintLayout) viewGroup;
            case 1:
                return (ConstraintLayout) viewGroup;
            case 2:
                return (ConstraintLayout) viewGroup;
            case 3:
                return (ConstraintLayout) viewGroup;
            case 4:
                return (ConstraintLayout) viewGroup;
            case 5:
                return (LinearLayout) viewGroup;
            case 6:
                return (ConstraintLayout) viewGroup;
            default:
                return (MaterialCardView) viewGroup;
        }
    }

    public /* synthetic */ a(ViewGroup viewGroup, View view, View view2, View view3, View view4, int i) {
        this.a = i;
        this.b = viewGroup;
        this.c = view;
        this.d = view2;
        this.e = view3;
        this.f = view4;
    }

    public a(ConstraintLayout constraintLayout, MaterialButton materialButton, MaterialButton materialButton2, View view, TextView textView) {
        this.a = 1;
        this.b = constraintLayout;
        this.d = materialButton;
        this.e = materialButton2;
        this.c = view;
        this.f = textView;
    }

    public a(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ProgressBar progressBar, TextView textView) {
        this.a = 4;
        this.b = constraintLayout;
        this.c = imageView;
        this.e = imageView2;
        this.d = progressBar;
        this.f = textView;
    }
}
