package com.ebay.kleinanzeigen.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import com.ebay.kleinanzeigen.R;
import ebk.design.android.bottom_sheet.BottomSheetContentLayout;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k2 implements androidx.viewbinding.a {
    public final BottomSheetContentLayout a;
    public final ComposeView b;

    public k2(BottomSheetContentLayout bottomSheetContentLayout, ComposeView composeView) {
        this.a = bottomSheetContentLayout;
        this.b = composeView;
    }

    public static k2 a(View view) {
        int i = R.id.compose_view;
        ComposeView composeView = (ComposeView) ebk.ui.base.compose.e.v(R.id.compose_view, view);
        if (composeView != null) {
            i = R.id.text_view_shipping_provider_question;
            if (((TextView) ebk.ui.base.compose.e.v(R.id.text_view_shipping_provider_question, view)) != null) {
                return new k2((BottomSheetContentLayout) view, composeView);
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
