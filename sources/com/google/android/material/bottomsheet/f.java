package com.google.android.material.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import androidx.appcompat.app.p0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class f extends p0 {
    @Override // androidx.fragment.app.v
    public final void dismiss() {
        k();
        super.dismiss();
    }

    @Override // androidx.fragment.app.v
    public final void dismissAllowingStateLoss() {
        k();
        super.dismissAllowingStateLoss();
    }

    public final void k() {
        Dialog dialog = getDialog();
        if (dialog instanceof e) {
            boolean z = ((e) dialog).h().I;
        }
    }

    @Override // androidx.appcompat.app.p0, androidx.fragment.app.v
    public Dialog onCreateDialog(Bundle bundle) {
        return new e(getContext(), getTheme());
    }
}
