package com.google.android.material.circularreveal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.camera.camera2.pipe.compat.e4;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class CircularRevealFrameLayout extends FrameLayout implements f {
    public final e4 a;

    public CircularRevealFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new e4((f) this);
    }

    @Override // com.google.android.material.circularreveal.f
    public final void a() {
        this.a.getClass();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        e4 e4Var = this.a;
        if (e4Var != null) {
            e4Var.r(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Override // com.google.android.material.circularreveal.f
    public final void e() {
        this.a.getClass();
    }

    @Override // com.google.android.material.circularreveal.f
    public final void f(Canvas canvas) {
        super.draw(canvas);
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return (Drawable) this.a.f;
    }

    @Override // com.google.android.material.circularreveal.f
    public int getCircularRevealScrimColor() {
        return ((Paint) this.a.d).getColor();
    }

    @Override // com.google.android.material.circularreveal.f
    public e getRevealInfo() {
        return this.a.z();
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        e4 e4Var = this.a;
        return e4Var != null ? e4Var.B() : super.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.f
    public final boolean j() {
        return super.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.f
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.a.J(drawable);
    }

    @Override // com.google.android.material.circularreveal.f
    public void setCircularRevealScrimColor(int i) {
        this.a.K(i);
    }

    @Override // com.google.android.material.circularreveal.f
    public void setRevealInfo(e eVar) {
        this.a.L(eVar);
    }

    public CircularRevealFrameLayout(Context context) {
        this(context, null);
    }
}
