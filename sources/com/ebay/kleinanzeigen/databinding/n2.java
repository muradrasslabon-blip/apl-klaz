package com.ebay.kleinanzeigen.databinding;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n2 implements androidx.viewbinding.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final EditText c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;

    public n2(ConstraintLayout constraintLayout, TextView textView, EditText editText, ImageView imageView, TextView textView2, TextView textView3) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = editText;
        this.d = imageView;
        this.e = textView2;
        this.f = textView3;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.a;
    }
}
