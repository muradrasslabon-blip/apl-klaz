package com.adyen.checkout.ui.core.internal.ui.view;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements AdapterView.OnItemClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ AddressFormInput b;

    public /* synthetic */ a(AddressFormInput addressFormInput, int i) {
        this.a = i;
        this.b = addressFormInput;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        int i2 = this.a;
        AddressFormInput addressFormInput = this.b;
        switch (i2) {
            case 0:
                AddressFormInput.h(addressFormInput, i);
                break;
            default:
                AddressFormInput.a(addressFormInput, i);
                break;
        }
    }
}
