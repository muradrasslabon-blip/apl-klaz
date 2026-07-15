package com.ebay.kleinanzeigen.databinding;

import android.view.LayoutInflater;
import com.ebay.kleinanzeigen.R;
import ebk.design.android.custom_views.form_controls.FormDropdown;
import ebk.design.android.custom_views.form_controls.FormInputSelector;
import ebk.design.android.custom_views.form_controls.FormInputSingleLine;
import ebk.ui.post_ad.location.LocationSearchAutoCompleteView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class l0 implements androidx.viewbinding.a {
    public static void a(LayoutInflater layoutInflater, FormDropdown formDropdown) {
        layoutInflater.inflate(R.layout.form_dropdown, formDropdown);
    }

    public static void b(LayoutInflater layoutInflater, FormInputSelector formInputSelector) {
        layoutInflater.inflate(R.layout.form_input_selector, formInputSelector);
    }

    public static void c(LayoutInflater layoutInflater, FormInputSingleLine formInputSingleLine) {
        layoutInflater.inflate(R.layout.form_input_single_line, formInputSingleLine);
    }

    public static void d(LayoutInflater layoutInflater, LocationSearchAutoCompleteView locationSearchAutoCompleteView) {
        layoutInflater.inflate(R.layout.ka_form_input_auto_complete, locationSearchAutoCompleteView);
    }
}
