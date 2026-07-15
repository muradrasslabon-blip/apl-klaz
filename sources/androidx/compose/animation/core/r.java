package androidx.compose.animation.core;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements v {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public r(float f, float f2, float f3, float f4) {
        int iE;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        if (!((Float.isNaN(f) || Float.isNaN(f2) || Float.isNaN(f3) || Float.isNaN(f4)) ? false : true)) {
            p0.a("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f + ", " + f2 + ", " + f3 + ", " + f4 + '.');
        }
        float[] fArr = new float[5];
        float f5 = (f2 - BitmapDescriptorFactory.HUE_RED) * 3.0f;
        float f6 = (f4 - f2) * 3.0f;
        float f7 = (1.0f - f4) * 3.0f;
        double d = f5;
        double d2 = f6;
        double d3 = f7;
        double d4 = d2 * 2.0d;
        double d5 = (d - d4) + d3;
        if (d5 == 0.0d) {
            iE = d2 == d3 ? 0 : androidx.compose.ui.graphics.d0.E((float) ((d4 - d3) / (d4 - (d3 * 2.0d))), fArr, 0);
        } else {
            double d6 = -Math.sqrt((d2 * d2) - (d3 * d));
            double d7 = (-d) + d2;
            int iE2 = androidx.compose.ui.graphics.d0.E((float) ((-(d6 + d7)) / d5), fArr, 0);
            int iE3 = androidx.compose.ui.graphics.d0.E((float) ((d6 - d7) / d5), fArr, iE2) + iE2;
            if (iE3 > 1) {
                float f8 = fArr[0];
                float f9 = fArr[1];
                if (f8 > f9) {
                    fArr[0] = f9;
                    fArr[1] = f8;
                } else if (f8 == f9) {
                    iE = iE3 - 1;
                }
                iE = iE3;
            } else {
                iE = iE3;
            }
        }
        float f10 = (f6 - f5) * 2.0f;
        int iE4 = androidx.compose.ui.graphics.d0.E((-f10) / (((f7 - f6) * 2.0f) - f10), fArr, iE) + iE;
        float fMin = Math.min(BitmapDescriptorFactory.HUE_RED, 1.0f);
        float fMax = Math.max(BitmapDescriptorFactory.HUE_RED, 1.0f);
        for (int i = 0; i < iE4; i++) {
            float f11 = fArr[i];
            float f12 = (((((((((f2 - f4) * 3.0f) + 1.0f) - BitmapDescriptorFactory.HUE_RED) * f11) + (((f4 - (f2 * 2.0f)) + BitmapDescriptorFactory.HUE_RED) * 3.0f)) * f11) + f5) * f11) + BitmapDescriptorFactory.HUE_RED;
            fMin = Math.min(fMin, f12);
            fMax = Math.max(fMax, f12);
        }
        long jA = androidx.collection.j.a(fMin, fMax);
        this.e = Float.intBitsToFloat((int) (jA >> 32));
        this.f = Float.intBitsToFloat((int) (jA & 4294967295L));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0092 A[PHI: r3
      0x0092: PHI (r3v27 float) = (r3v5 float), (r3v16 float), (r3v21 float), (r3v31 float), (r3v36 float) binds: [B:128:0x0236, B:117:0x0206, B:92:0x01bb, B:47:0x00e5, B:22:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0162 A[PHI: r12
      0x0162: PHI (r12v41 float) = (r12v25 float), (r12v36 float) binds: [B:68:0x0160, B:81:0x0191] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.compose.animation.core.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float b(float r27) {
        /*
            Method dump skipped, instruction units count: 658
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.r.b(float):float");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.a == rVar.a && this.b == rVar.b && this.c == rVar.c && this.d == rVar.d;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + androidx.appcompat.app.s.b(this.c, androidx.appcompat.app.s.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CubicBezierEasing(a=");
        sb.append(this.a);
        sb.append(", b=");
        sb.append(this.b);
        sb.append(", c=");
        sb.append(this.c);
        sb.append(", d=");
        return androidx.appcompat.app.s.t(sb, this.d, ')');
    }
}
