package com.ebay.kleinanzeigen.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.Spinner;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b3 implements androidx.viewbinding.a {
    public final LinearLayout a;
    public final View b;
    public final Spinner c;

    public b3(LinearLayout linearLayout, View view, Spinner spinner) {
        this.a = linearLayout;
        this.b = view;
        this.c = spinner;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.a;
    }
}
