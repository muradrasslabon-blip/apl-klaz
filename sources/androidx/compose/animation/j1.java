package androidx.compose.animation;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j1 implements androidx.compose.animation.core.a0 {
    public float a;
    public float b;

    public /* synthetic */ j1(float f, float f2, float f3, float f4) {
        this.a = f3;
        this.b = f4;
    }

    public i1 a(float f) {
        double dB = b(f);
        double d = k1.a;
        double d2 = d - 1.0d;
        return new i1(f, (float) (Math.exp((d / d2) * dB) * ((double) (this.a * this.b))), (long) (Math.exp(dB / d2) * 1000.0d));
    }

    public double b(float f) {
        float[] fArr = b.a;
        return Math.log(((double) (Math.abs(f) * 0.35f)) / ((double) (this.a * this.b)));
    }

    @Override // androidx.compose.animation.core.a0
    public float c(float f, float f2, long j) {
        float f3 = this.b;
        return ((f2 / f3) * ((float) Math.exp((f3 * (j / 1000000)) / 1000.0f))) + (f - (f2 / f3));
    }

    public float d(androidx.graphics.shapes.c cVar) {
        cVar.getClass();
        float fA = cVar.a();
        float f = this.a;
        float fB = cVar.b();
        float f2 = this.b;
        float fA2 = androidx.graphics.shapes.n.a(fA - f, fB - f2);
        float[] fArr = cVar.a;
        float fA3 = fA2 - androidx.graphics.shapes.n.a(fArr[0] - f, fArr[1] - f2);
        float f3 = androidx.graphics.shapes.n.c;
        float fD = androidx.graphics.shapes.n.d(fA3, f3);
        return fD > f3 - 1.0E-4f ? BitmapDescriptorFactory.HUE_RED : fD;
    }

    @Override // androidx.compose.animation.core.a0
    public float f() {
        return this.a;
    }

    @Override // androidx.compose.animation.core.a0
    public long h(float f) {
        return ((long) ((((float) Math.log(this.a / Math.abs(f))) * 1000.0f) / this.b)) * 1000000;
    }

    @Override // androidx.compose.animation.core.a0
    public float i(float f, float f2) {
        if (Math.abs(f2) <= this.a) {
            return f;
        }
        double dLog = Math.log(Math.abs(r1 / f2));
        float f3 = this.b;
        return ((f2 / f3) * ((float) Math.exp((((double) f3) * ((dLog / ((double) f3)) * 1000.0d)) / 1000.0d))) + (f - (f2 / f3));
    }

    @Override // androidx.compose.animation.core.a0
    public float j(long j, float f) {
        return f * ((float) Math.exp(((j / 1000000) / 1000.0f) * this.b));
    }

    public j1(float f, float f2) {
        this.a = f;
        this.b = f2;
    }
}
