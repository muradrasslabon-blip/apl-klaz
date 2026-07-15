package com.ebay.kleinanzeigen.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class y2 implements androidx.viewbinding.a {
    public final /* synthetic */ int a;
    public final TextView b;

    public /* synthetic */ y2(TextView textView, int i) {
        this.a = i;
        this.b = textView;
    }

    public static y2 a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ka_list_item_location_picker_suggestions_header, viewGroup, false);
        if (viewInflate != null) {
            return new y2((TextView) viewInflate, 1);
        }
        com.braze.models.r.c("rootView");
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i = this.a;
        return this.b;
    }
}
