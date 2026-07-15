package com.ebay.kleinanzeigen.databinding;

import android.view.View;
import android.widget.LinearLayout;
import com.ebay.kleinanzeigen.R;
import ebk.ui.custom_views.EbkViewPager;
import me.relex.circleindicator.CircleIndicator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a2 implements androidx.viewbinding.a {
    public final LinearLayout a;
    public final EbkViewPager b;
    public final CircleIndicator c;

    public a2(LinearLayout linearLayout, EbkViewPager ebkViewPager, CircleIndicator circleIndicator) {
        this.a = linearLayout;
        this.b = ebkViewPager;
        this.c = circleIndicator;
    }

    public static a2 a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.dialog_pager;
        EbkViewPager ebkViewPager = (EbkViewPager) ebk.ui.base.compose.e.v(R.id.dialog_pager, view);
        if (ebkViewPager != null) {
            i = R.id.dialog_pager_indicator;
            CircleIndicator circleIndicator = (CircleIndicator) ebk.ui.base.compose.e.v(R.id.dialog_pager_indicator, view);
            if (circleIndicator != null) {
                return new a2(linearLayout, ebkViewPager, circleIndicator);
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
