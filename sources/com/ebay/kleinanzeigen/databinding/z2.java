package com.ebay.kleinanzeigen.databinding;

import android.view.View;
import android.widget.RadioGroup;
import ebk.ui.custom_views.fields.restorables.RestorableRadioButton;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class z2 implements androidx.viewbinding.a {
    public final RadioGroup a;
    public final RestorableRadioButton b;
    public final RestorableRadioButton c;
    public final RadioGroup d;

    public z2(RadioGroup radioGroup, RestorableRadioButton restorableRadioButton, RestorableRadioButton restorableRadioButton2, RadioGroup radioGroup2) {
        this.a = radioGroup;
        this.b = restorableRadioButton;
        this.c = restorableRadioButton2;
        this.d = radioGroup2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.a;
    }
}
