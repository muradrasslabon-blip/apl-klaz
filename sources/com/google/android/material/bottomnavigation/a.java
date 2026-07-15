package com.google.android.material.bottomnavigation;

import android.content.Context;
import com.ebay.kleinanzeigen.R;
import com.google.android.material.navigation.g;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class a extends g {
    public a(Context context) {
        super(context);
    }

    @Override // com.google.android.material.navigation.g
    public int getItemDefaultMarginResId() {
        return R.dimen.design_bottom_navigation_margin;
    }

    @Override // com.google.android.material.navigation.g
    public int getItemLayoutResId() {
        return R.layout.design_bottom_navigation_item;
    }
}
