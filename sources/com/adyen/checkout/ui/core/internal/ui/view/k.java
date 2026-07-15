package com.adyen.checkout.ui.core.internal.ui.view;

import android.content.DialogInterface;
import ebk.design.examples.xml.OtherActivity;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;

    public /* synthetic */ k(int i) {
        this.a = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.a) {
            case 0:
                dialogInterface.dismiss();
                break;
            case 1:
                int i2 = OtherActivity.f;
                dialogInterface.getClass();
                break;
            case 2:
                int i3 = OtherActivity.f;
                dialogInterface.getClass();
                break;
            case 3:
                break;
            case 4:
                dialogInterface.dismiss();
                break;
            default:
                dialogInterface.dismiss();
                break;
        }
    }

    private final void a(DialogInterface dialogInterface, int i) {
    }
}
