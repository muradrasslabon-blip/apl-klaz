package com.caverock.androidsvg;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class l0 implements Cloneable {
    public final float a;
    public final f2 b;

    public l0(float f) {
        this.a = f;
        this.b = f2.px;
    }

    public final float a(s2 s2Var) {
        if (this.b != f2.percent) {
            return d(s2Var);
        }
        q2 q2Var = (q2) s2Var.c;
        androidx.compose.ui.geometry.a aVar = q2Var.g;
        if (aVar == null) {
            aVar = q2Var.f;
        }
        float f = this.a;
        if (aVar == null) {
            return f;
        }
        float fSqrt = aVar.d;
        if (fSqrt != aVar.e) {
            fSqrt = (float) (Math.sqrt((r0 * r0) + (fSqrt * fSqrt)) / 1.414213562373095d);
        }
        return (f * fSqrt) / 100.0f;
    }

    public final float b(s2 s2Var, float f) {
        return this.b == f2.percent ? (this.a * f) / 100.0f : d(s2Var);
    }

    public final float c() {
        float f;
        float f2;
        int i = y.a[this.b.ordinal()];
        float f3 = this.a;
        if (i == 1) {
            return f3;
        }
        switch (i) {
            case 4:
                return f3 * 96.0f;
            case 5:
                f = f3 * 96.0f;
                f2 = 2.54f;
                break;
            case 6:
                f = f3 * 96.0f;
                f2 = 25.4f;
                break;
            case 7:
                f = f3 * 96.0f;
                f2 = 72.0f;
                break;
            case 8:
                f = f3 * 96.0f;
                f2 = 6.0f;
                break;
            default:
                return f3;
        }
        return f / f2;
    }

    public final float d(s2 s2Var) {
        float textSize;
        int i = y.a[this.b.ordinal()];
        float f = this.a;
        switch (i) {
            case 2:
                textSize = ((q2) s2Var.c).d.getTextSize();
                break;
            case 3:
                textSize = ((q2) s2Var.c).d.getTextSize() / 2.0f;
                break;
            case 4:
                s2Var.getClass();
                return f * 96.0f;
            case 5:
                s2Var.getClass();
                return (f * 96.0f) / 2.54f;
            case 6:
                s2Var.getClass();
                return (f * 96.0f) / 25.4f;
            case 7:
                s2Var.getClass();
                return (f * 96.0f) / 72.0f;
            case 8:
                s2Var.getClass();
                return (f * 96.0f) / 6.0f;
            case 9:
                q2 q2Var = (q2) s2Var.c;
                androidx.compose.ui.geometry.a aVar = q2Var.g;
                if (aVar == null) {
                    aVar = q2Var.f;
                }
                if (aVar != null) {
                    return (f * aVar.d) / 100.0f;
                }
            default:
                return f;
        }
        return textSize * f;
    }

    public final float e(s2 s2Var) {
        if (this.b != f2.percent) {
            return d(s2Var);
        }
        q2 q2Var = (q2) s2Var.c;
        androidx.compose.ui.geometry.a aVar = q2Var.g;
        if (aVar == null) {
            aVar = q2Var.f;
        }
        float f = this.a;
        return aVar == null ? f : (f * aVar.e) / 100.0f;
    }

    public final boolean f() {
        return this.a < BitmapDescriptorFactory.HUE_RED;
    }

    public final boolean g() {
        return this.a == BitmapDescriptorFactory.HUE_RED;
    }

    public final String toString() {
        return String.valueOf(this.a) + this.b;
    }

    public l0(float f, f2 f2Var) {
        this.a = f;
        this.b = f2Var;
    }
}
