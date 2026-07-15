package com.google.android.material.navigation;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends FrameLayout implements j {
    public boolean a;
    public boolean b;
    public boolean c;

    public final void a() {
        setVisibility((!this.c || (!this.a && this.b)) ? 8 : 0);
    }

    @Override // androidx.appcompat.view.menu.c0
    public final void c(androidx.appcompat.view.menu.r rVar) {
        a();
    }

    @Override // androidx.appcompat.view.menu.c0
    public androidx.appcompat.view.menu.r getItemData() {
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setDividersEnabled(boolean z) {
        this.c = z;
        a();
    }

    @Override // com.google.android.material.navigation.j
    public void setExpanded(boolean z) {
        this.a = z;
        a();
    }

    @Override // com.google.android.material.navigation.j
    public void setOnlyShowWhenExpanded(boolean z) {
        this.b = z;
        a();
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
    }

    public void setIcon(Drawable drawable) {
    }

    public void setTitle(CharSequence charSequence) {
    }

    public void setShortcut(boolean z, char c) {
    }
}
