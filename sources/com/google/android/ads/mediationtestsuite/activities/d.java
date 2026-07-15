package com.google.android.ads.mediationtestsuite.activities;

import android.content.DialogInterface;
import android.widget.CheckBox;
import androidx.appcompat.app.k;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements DialogInterface.OnShowListener {
    public final /* synthetic */ CheckBox a;

    public d(CheckBox checkBox) {
        this.a = checkBox;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        k kVar = (k) dialogInterface;
        kVar.g(-1).setEnabled(false);
        this.a.setOnCheckedChangeListener(new androidx.preference.a(kVar, 3));
    }
}
