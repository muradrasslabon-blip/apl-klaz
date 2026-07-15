package com.google.android.material.progressindicator;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.checkbox.MaterialCheckBox;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public androidx.vectordrawable.graphics.drawable.b a;
    public final /* synthetic */ int b;
    public final /* synthetic */ View c;

    public /* synthetic */ c(int i, View view) {
        this.b = i;
        this.c = view;
    }

    public final void a(Drawable drawable) {
        int i = this.b;
        View view = this.c;
        switch (i) {
            case 0:
                d dVar = (d) view;
                dVar.setIndeterminate(false);
                dVar.setProgressCompat(dVar.b, dVar.c);
                break;
            case 1:
                d dVar2 = (d) view;
                if (!dVar2.g) {
                    dVar2.setVisibility(dVar2.h);
                }
                break;
            default:
                ColorStateList colorStateList = ((MaterialCheckBox) view).o;
                if (colorStateList != null) {
                    drawable.setTintList(colorStateList);
                }
                break;
        }
    }

    public void b(Drawable drawable) {
        switch (this.b) {
            case 2:
                MaterialCheckBox materialCheckBox = (MaterialCheckBox) this.c;
                ColorStateList colorStateList = materialCheckBox.o;
                if (colorStateList != null) {
                    drawable.setTint(colorStateList.getColorForState(materialCheckBox.s, colorStateList.getDefaultColor()));
                }
                break;
        }
    }

    public final void c(Drawable drawable) {
    }
}
