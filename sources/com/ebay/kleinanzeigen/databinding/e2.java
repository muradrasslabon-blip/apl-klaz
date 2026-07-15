package com.ebay.kleinanzeigen.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ebay.kleinanzeigen.R;
import ebk.ui.custom_views.EBKEmptyView;
import ebk.ui.custom_views.EbkSwipeRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e2 implements androidx.viewbinding.a {
    public final LinearLayout a;
    public final EBKEmptyView b;
    public final RecyclerView c;
    public final EbkSwipeRefreshLayout d;

    public e2(LinearLayout linearLayout, EBKEmptyView eBKEmptyView, RecyclerView recyclerView, EbkSwipeRefreshLayout ebkSwipeRefreshLayout) {
        this.a = linearLayout;
        this.b = eBKEmptyView;
        this.c = recyclerView;
        this.d = ebkSwipeRefreshLayout;
    }

    public static e2 a(View view) {
        int i = R.id.saved_searches_empty_view;
        EBKEmptyView eBKEmptyView = (EBKEmptyView) ebk.ui.base.compose.e.v(R.id.saved_searches_empty_view, view);
        if (eBKEmptyView != null) {
            i = R.id.saved_searches_recycler_view;
            RecyclerView recyclerView = (RecyclerView) ebk.ui.base.compose.e.v(R.id.saved_searches_recycler_view, view);
            if (recyclerView != null) {
                i = R.id.swipe_refresh_layout;
                EbkSwipeRefreshLayout ebkSwipeRefreshLayout = (EbkSwipeRefreshLayout) ebk.ui.base.compose.e.v(R.id.swipe_refresh_layout, view);
                if (ebkSwipeRefreshLayout != null) {
                    return new e2((LinearLayout) view, eBKEmptyView, recyclerView, ebkSwipeRefreshLayout);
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
