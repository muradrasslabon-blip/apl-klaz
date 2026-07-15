package com.ebay.kleinanzeigen.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ebay.kleinanzeigen.R;
import ebk.design.android.custom_views.KdsSearchbar;
import ebk.ui.custom_views.ProfilePictureView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 implements androidx.viewbinding.a {
    public final /* synthetic */ int a;
    public final LinearLayout b;
    public final ImageView c;
    public final ImageView d;
    public final TextView e;

    public /* synthetic */ d0(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, TextView textView, int i) {
        this.a = i;
        this.b = linearLayout;
        this.c = imageView;
        this.d = imageView2;
        this.e = textView;
    }

    public static d0 a(LayoutInflater layoutInflater, KdsSearchbar kdsSearchbar) {
        View viewInflate = layoutInflater.inflate(R.layout.view_kds_searchbar, (ViewGroup) kdsSearchbar, false);
        kdsSearchbar.addView(viewInflate);
        int i = R.id.search_bar_clear_icon;
        ImageView imageView = (ImageView) ebk.ui.base.compose.e.v(R.id.search_bar_clear_icon, viewInflate);
        if (imageView != null) {
            i = R.id.search_bar_location_button;
            ImageView imageView2 = (ImageView) ebk.ui.base.compose.e.v(R.id.search_bar_location_button, viewInflate);
            if (imageView2 != null) {
                i = R.id.search_bar_text;
                TextView textView = (TextView) ebk.ui.base.compose.e.v(R.id.search_bar_text, viewInflate);
                if (textView != null) {
                    return new d0((LinearLayout) viewInflate, imageView, imageView2, textView, 1);
                }
            }
        }
        com.braze.models.r.c("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    public static d0 b(LayoutInflater layoutInflater, ProfilePictureView profilePictureView) {
        View viewInflate = layoutInflater.inflate(R.layout.ka_custom_view_profile_picture, (ViewGroup) profilePictureView, false);
        profilePictureView.addView(viewInflate);
        int i = R.id.empty_profile_picture_view;
        ImageView imageView = (ImageView) ebk.ui.base.compose.e.v(R.id.empty_profile_picture_view, viewInflate);
        if (imageView != null) {
            i = R.id.store_profile_photo;
            ImageView imageView2 = (ImageView) ebk.ui.base.compose.e.v(R.id.store_profile_photo, viewInflate);
            if (imageView2 != null) {
                i = R.id.user_profile_picture_view;
                TextView textView = (TextView) ebk.ui.base.compose.e.v(R.id.user_profile_picture_view, viewInflate);
                if (textView != null) {
                    return new d0((LinearLayout) viewInflate, imageView, imageView2, textView, 0);
                }
            }
        }
        com.braze.models.r.c("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        switch (this.a) {
        }
        return this.b;
    }
}
