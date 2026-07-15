package com.ebay.kleinanzeigen.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.google.android.material.chip.ChipGroup;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a3 implements androidx.viewbinding.a {
    public final /* synthetic */ int a;
    public final ViewGroup b;

    public /* synthetic */ a3(ViewGroup viewGroup, int i) {
        this.a = i;
        this.b = viewGroup;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i = this.a;
        ViewGroup viewGroup = this.b;
        switch (i) {
            case 0:
                return (RelativeLayout) viewGroup;
            default:
                return (ChipGroup) viewGroup;
        }
    }
}
