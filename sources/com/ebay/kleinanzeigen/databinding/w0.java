package com.ebay.kleinanzeigen.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class w0 implements androidx.viewbinding.a {
    public final NestedScrollView a;
    public final TextView b;
    public final TextView c;

    public w0(NestedScrollView nestedScrollView, TextView textView, TextView textView2) {
        this.a = nestedScrollView;
        this.b = textView;
        this.c = textView2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.a;
    }
}
