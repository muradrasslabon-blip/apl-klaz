package com.ebay.kleinanzeigen.databinding;

import android.view.View;
import android.widget.LinearLayout;
import com.ebay.kleinanzeigen.R;
import com.google.android.material.button.MaterialButton;
import ebk.ui.custom_views.EbkViewPager;
import me.relex.circleindicator.CircleIndicator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class x1 implements androidx.viewbinding.a {
    public final LinearLayout a;
    public final EbkViewPager b;
    public final CircleIndicator c;
    public final MaterialButton d;

    public x1(LinearLayout linearLayout, EbkViewPager ebkViewPager, CircleIndicator circleIndicator, MaterialButton materialButton) {
        this.a = linearLayout;
        this.b = ebkViewPager;
        this.c = circleIndicator;
        this.d = materialButton;
    }

    public static x1 a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.dialog_pager;
        EbkViewPager ebkViewPager = (EbkViewPager) ebk.ui.base.compose.e.v(R.id.dialog_pager, view);
        if (ebkViewPager != null) {
            i = R.id.dialog_pager_indicator;
            CircleIndicator circleIndicator = (CircleIndicator) ebk.ui.base.compose.e.v(R.id.dialog_pager_indicator, view);
            if (circleIndicator != null) {
                i = R.id.more_info_button;
                MaterialButton materialButton = (MaterialButton) ebk.ui.base.compose.e.v(R.id.more_info_button, view);
                if (materialButton != null) {
                    return new x1(linearLayout, ebkViewPager, circleIndicator, materialButton);
                }
            }
        }
        com.braze.models.r.c("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.a;
    }
}
