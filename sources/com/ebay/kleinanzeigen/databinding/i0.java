package com.ebay.kleinanzeigen.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i0 implements androidx.viewbinding.a {
    public final /* synthetic */ int a = 1;
    public final ConstraintLayout b;
    public final TextView c;
    public final TextView d;

    public i0(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.b = constraintLayout;
        this.c = textView;
        this.d = textView2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i = this.a;
        return this.b;
    }

    public i0(ConstraintLayout constraintLayout, TextView textView, MaterialButton materialButton, TextView textView2, MaterialButton materialButton2) {
        this.b = constraintLayout;
        this.c = textView;
        this.d = textView2;
    }
}
