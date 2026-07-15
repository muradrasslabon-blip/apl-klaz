package com.ebay.kleinanzeigen.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k0 implements androidx.viewbinding.a {
    public final /* synthetic */ int a;
    public final LinearLayout b;
    public final TextView c;

    public k0(LinearLayout linearLayout, MaterialButton materialButton, TextView textView) {
        this.a = 0;
        this.b = linearLayout;
        this.c = textView;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        switch (this.a) {
        }
        return this.b;
    }

    public /* synthetic */ k0(LinearLayout linearLayout, TextView textView, int i) {
        this.a = i;
        this.b = linearLayout;
        this.c = textView;
    }
}
