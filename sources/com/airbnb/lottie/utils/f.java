package com.airbnb.lottie.utils;

import android.animation.Animator;
import android.graphics.PointF;
import android.view.Choreographer;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends a implements Choreographer.FrameCallback {
    public float d;
    public boolean e;
    public long f;
    public float g;
    public float h;
    public int i;
    public float j;
    public float k;
    public com.airbnb.lottie.i l;
    public boolean m;
    public boolean n;

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        a(g());
        h(true);
    }

    public final float d() {
        com.airbnb.lottie.i iVar = this.l;
        if (iVar == null) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        float f = this.h;
        float f2 = iVar.l;
        return (f - f2) / (iVar.m - f2);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        boolean z = false;
        if (this.m) {
            h(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        com.airbnb.lottie.i iVar = this.l;
        if (iVar == null || !this.m) {
            return;
        }
        com.airbnb.lottie.a aVar = com.airbnb.lottie.d.a;
        float fAbs = (this.f != 0 ? j - r2 : 0L) / ((1.0E9f / iVar.n) / Math.abs(this.d));
        float f = this.g;
        if (g()) {
            fAbs = -fAbs;
        }
        float f2 = f + fAbs;
        float f3 = f();
        float fE = e();
        PointF pointF = h.a;
        if (f2 >= f3 && f2 <= fE) {
            z = true;
        }
        float f4 = this.g;
        float fB = h.b(f2, f(), e());
        this.g = fB;
        if (this.n) {
            fB = (float) Math.floor(fB);
        }
        this.h = fB;
        this.f = j;
        if (z) {
            if (!this.n || this.g != f4) {
                c();
            }
        } else if (getRepeatCount() == -1 || this.i < getRepeatCount()) {
            if (getRepeatMode() == 2) {
                this.e = !this.e;
                this.d = -this.d;
            } else {
                float fE2 = g() ? e() : f();
                this.g = fE2;
                this.h = fE2;
            }
            this.f = j;
            if (!this.n || this.g != f4) {
                c();
            }
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
            }
            this.i++;
        } else {
            float f5 = this.d < BitmapDescriptorFactory.HUE_RED ? f() : e();
            this.g = f5;
            this.h = f5;
            h(true);
            if (!this.n || this.g != f4) {
                c();
            }
            a(g());
        }
        if (this.l != null) {
            float f6 = this.h;
            float f7 = this.j;
            if (f6 < f7 || f6 > this.k) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(f7), Float.valueOf(this.k), Float.valueOf(this.h)));
            }
        }
        com.airbnb.lottie.a aVar2 = com.airbnb.lottie.d.a;
    }

    public final float e() {
        com.airbnb.lottie.i iVar = this.l;
        if (iVar == null) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        float f = this.k;
        return f == 2.1474836E9f ? iVar.m : f;
    }

    public final float f() {
        com.airbnb.lottie.i iVar = this.l;
        if (iVar == null) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        float f = this.j;
        return f == -2.1474836E9f ? iVar.l : f;
    }

    public final boolean g() {
        return this.d < BitmapDescriptorFactory.HUE_RED;
    }

    @Override // android.animation.ValueAnimator
    public final float getAnimatedFraction() {
        float f;
        float fE;
        float f2;
        if (this.l == null) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        if (g()) {
            f = e() - this.h;
            fE = e();
            f2 = f();
        } else {
            f = this.h - f();
            fE = e();
            f2 = f();
        }
        return f / (fE - f2);
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        return Float.valueOf(d());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        com.airbnb.lottie.i iVar = this.l;
        if (iVar == null) {
            return 0L;
        }
        return (long) iVar.b();
    }

    public final void h(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.m = false;
        }
    }

    public final void i(float f) {
        if (this.g == f) {
            return;
        }
        float fB = h.b(f, f(), e());
        this.g = fB;
        if (this.n) {
            fB = (float) Math.floor(fB);
        }
        this.h = fB;
        this.f = 0L;
        c();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.m;
    }

    public final void j(float f, float f2) {
        if (f > f2) {
            androidx.compose.ui.graphics.colorspace.c.m("minFrame (", f, ") must be <= maxFrame (", f2, ")");
            return;
        }
        com.airbnb.lottie.i iVar = this.l;
        float f3 = iVar == null ? -3.4028235E38f : iVar.l;
        float f4 = iVar == null ? Float.MAX_VALUE : iVar.m;
        float fB = h.b(f, f3, f4);
        float fB2 = h.b(f2, f3, f4);
        if (fB == this.j && fB2 == this.k) {
            return;
        }
        this.j = fB;
        this.k = fB2;
        i((int) h.b(this.h, fB, fB2));
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.e) {
            return;
        }
        this.e = false;
        this.d = -this.d;
    }
}
