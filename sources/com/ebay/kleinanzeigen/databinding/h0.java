package com.ebay.kleinanzeigen.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h0 implements androidx.viewbinding.a {
    public final /* synthetic */ int a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;

    public /* synthetic */ h0(LinearLayout linearLayout, TextView textView, TextView textView2, int i) {
        this.a = i;
        this.b = linearLayout;
        this.c = textView;
        this.d = textView2;
    }

    public static h0 a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        int i = 0;
        View viewInflate = layoutInflater.inflate(R.layout.ka_custom_view_srp2_refine_filter_input_selector, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        int i2 = R.id.selector_chevron_image_view;
        if (((ImageView) ebk.ui.base.compose.e.v(R.id.selector_chevron_image_view, viewInflate)) != null) {
            i2 = R.id.selector_header;
            TextView textView = (TextView) ebk.ui.base.compose.e.v(R.id.selector_header, viewInflate);
            if (textView != null) {
                i2 = R.id.selector_text;
                TextView textView2 = (TextView) ebk.ui.base.compose.e.v(R.id.selector_text, viewInflate);
                if (textView2 != null) {
                    return new h0((LinearLayout) viewInflate, textView, textView2, i);
                }
            }
        }
        com.braze.models.r.c("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        switch (this.a) {
        }
        return this.b;
    }
}
