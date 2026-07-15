package com.ebay.kleinanzeigen.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class w1 implements androidx.viewbinding.a {
    public final LinearLayout a;
    public final ComposeView b;

    public w1(LinearLayout linearLayout, ComposeView composeView) {
        this.a = linearLayout;
        this.b = composeView;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.a;
    }
}
