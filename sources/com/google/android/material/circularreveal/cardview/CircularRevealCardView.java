package com.google.android.material.circularreveal.cardview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.camera.camera2.pipe.compat.e4;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.circularreveal.e;
import com.google.android.material.circularreveal.f;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class CircularRevealCardView extends MaterialCardView implements f {
    public final e4 n;

    public CircularRevealCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.n = new e4((f) this);
    }

    @Override // com.google.android.material.circularreveal.f
    public final void a() {
        this.n.getClass();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        e4 e4Var = this.n;
        if (e4Var != null) {
            e4Var.r(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Override // com.google.android.material.circularreveal.f
    public final void e() {
        this.n.getClass();
    }

    @Override // com.google.android.material.circularreveal.f
    public final void f(Canvas canvas) {
        super.draw(canvas);
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return (Drawable) this.n.f;
    }

    @Override // com.google.android.material.circularreveal.f
    public int getCircularRevealScrimColor() {
        return ((Paint) this.n.d).getColor();
    }

    @Override // com.google.android.material.circularreveal.f
    public e getRevealInfo() {
        return this.n.z();
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        e4 e4Var = this.n;
        return e4Var != null ? e4Var.B() : super.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.f
    public final boolean j() {
        return super.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.f
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.n.J(drawable);
    }

    @Override // com.google.android.material.circularreveal.f
    public void setCircularRevealScrimColor(int i) {
        this.n.K(i);
    }

    @Override // com.google.android.material.circularreveal.f
    public void setRevealInfo(e eVar) {
        this.n.L(eVar);
    }

    public CircularRevealCardView(Context context) {
        this(context, null);
    }
}
