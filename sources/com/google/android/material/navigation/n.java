package com.google.android.material.navigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends FrameLayout implements j {
    public final TextView a;
    public boolean b;
    public boolean c;
    public androidx.appcompat.view.menu.r d;
    public ColorStateList e;

    public n(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(R.layout.m3_navigation_menu_subheader, (ViewGroup) this, true);
        this.a = (TextView) findViewById(R.id.navigation_menu_subheader_label);
    }

    public final void a() {
        androidx.appcompat.view.menu.r rVar = this.d;
        if (rVar != null) {
            setVisibility((!rVar.isVisible() || (!this.b && this.c)) ? 8 : 0);
        }
    }

    @Override // androidx.appcompat.view.menu.c0
    public final void c(androidx.appcompat.view.menu.r rVar) {
        this.d = rVar;
        rVar.setCheckable(false);
        this.a.setText(rVar.e);
        a();
    }

    @Override // androidx.appcompat.view.menu.c0
    public androidx.appcompat.view.menu.r getItemData() {
        return this.d;
    }

    @Override // com.google.android.material.navigation.j
    public void setExpanded(boolean z) {
        this.b = z;
        a();
    }

    @Override // com.google.android.material.navigation.j
    public void setOnlyShowWhenExpanded(boolean z) {
        this.c = z;
        a();
    }

    public void setTextAppearance(int i) {
        TextView textView = this.a;
        textView.setTextAppearance(i);
        ColorStateList colorStateList = this.e;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.e = colorStateList;
        if (colorStateList != null) {
            this.a.setTextColor(colorStateList);
        }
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
