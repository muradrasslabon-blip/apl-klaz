package com.airbnb.lottie.compose;

import androidx.compose.foundation.v1;
import androidx.compose.runtime.b1;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.o2;
import androidx.compose.runtime.y2;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements y2 {
    public final b1 a;
    public final b1 b;
    public final b1 c;
    public final b1 d;
    public final b1 e;
    public final b1 f;
    public final b1 g;
    public final h0 h;
    public final b1 i;
    public final b1 j;
    public final b1 k;
    public final b1 l;
    public final h0 m;
    public final v1 n;

    public i() {
        Boolean bool = Boolean.FALSE;
        this.a = androidx.compose.runtime.s.I(bool);
        this.b = androidx.compose.runtime.s.I(1);
        this.c = androidx.compose.runtime.s.I(1);
        this.d = androidx.compose.runtime.s.I(bool);
        this.e = androidx.compose.runtime.s.I(null);
        this.f = androidx.compose.runtime.s.I(Float.valueOf(1.0f));
        this.g = androidx.compose.runtime.s.I(bool);
        this.h = androidx.compose.runtime.s.t(new g(this, 1));
        this.i = androidx.compose.runtime.s.I(null);
        Float fValueOf = Float.valueOf(BitmapDescriptorFactory.HUE_RED);
        this.j = androidx.compose.runtime.s.I(fValueOf);
        this.k = androidx.compose.runtime.s.I(fValueOf);
        this.l = androidx.compose.runtime.s.I(Long.MIN_VALUE);
        this.m = androidx.compose.runtime.s.t(new g(this, 0));
        androidx.compose.runtime.s.t(new g(this, 2));
        this.n = new v1();
    }

    public static final boolean b(i iVar, int i, long j) {
        com.airbnb.lottie.i iVarF = iVar.f();
        b1 b1Var = iVar.j;
        h0 h0Var = iVar.h;
        b1 b1Var2 = iVar.l;
        if (iVarF == null) {
            return true;
        }
        long jLongValue = ((Number) ((o2) b1Var2).getValue()).longValue() == Long.MIN_VALUE ? 0L : j - ((Number) ((o2) b1Var2).getValue()).longValue();
        ((o2) b1Var2).setValue(Long.valueOf(j));
        p pVarD = iVar.d();
        float f = pVarD != null ? pVarD.a : 0.0f;
        iVar.d();
        float fFloatValue = ((Number) h0Var.getValue()).floatValue() * ((jLongValue / 1000000) / iVarF.b());
        float fFloatValue2 = ((Number) h0Var.getValue()).floatValue() < BitmapDescriptorFactory.HUE_RED ? f - (((Number) ((o2) b1Var).getValue()).floatValue() + fFloatValue) : (((Number) ((o2) b1Var).getValue()).floatValue() + fFloatValue) - 1.0f;
        if (f == 1.0f) {
            iVar.l(f);
            return false;
        }
        if (fFloatValue2 < BitmapDescriptorFactory.HUE_RED) {
            iVar.l(io.ktor.util.r.c(((Number) ((o2) b1Var).getValue()).floatValue(), f, 1.0f) + fFloatValue);
            return true;
        }
        float f2 = 1.0f - f;
        int i2 = (int) (fFloatValue2 / f2);
        int i3 = i2 + 1;
        if (iVar.h() + i3 > i) {
            iVar.l(iVar.g());
            iVar.k(i);
            return false;
        }
        iVar.k(iVar.h() + i3);
        float f3 = fFloatValue2 - (i2 * f2);
        iVar.l(((Number) h0Var.getValue()).floatValue() < BitmapDescriptorFactory.HUE_RED ? 1.0f - f3 : f + f3);
        return true;
    }

    public static final void c(i iVar, boolean z) {
        ((o2) iVar.a).setValue(Boolean.valueOf(z));
    }

    public final p d() {
        return (p) ((o2) this.e).getValue();
    }

    public final com.airbnb.lottie.i f() {
        return (com.airbnb.lottie.i) ((o2) this.i).getValue();
    }

    public final float g() {
        return ((Number) this.m.getValue()).floatValue();
    }

    @Override // androidx.compose.runtime.y2
    public final Object getValue() {
        return Float.valueOf(i());
    }

    public final int h() {
        return ((Number) ((o2) this.b).getValue()).intValue();
    }

    public final float i() {
        return ((Number) ((o2) this.k).getValue()).floatValue();
    }

    public final float j() {
        return ((Number) ((o2) this.f).getValue()).floatValue();
    }

    public final void k(int i) {
        ((o2) this.b).setValue(Integer.valueOf(i));
    }

    public final void l(float f) {
        com.airbnb.lottie.i iVarF;
        ((o2) this.j).setValue(Float.valueOf(f));
        if (((Boolean) ((o2) this.g).getValue()).booleanValue() && (iVarF = f()) != null) {
            f -= f % (1.0f / iVarF.n);
        }
        ((o2) this.k).setValue(Float.valueOf(f));
    }
}
