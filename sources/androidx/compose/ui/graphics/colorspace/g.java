package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class g {
    public final b a;
    public final b b;
    public final b c;
    public final float[] d;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public g(androidx.compose.ui.graphics.colorspace.b r9, androidx.compose.ui.graphics.colorspace.b r10, int r11) {
        /*
            r8 = this;
            long r0 = r9.b
            r2 = 12884901888(0x300000000, double:6.365987373E-314)
            boolean r0 = androidx.compose.ui.graphics.colorspace.j.f(r0, r2)
            if (r0 == 0) goto L12
            androidx.compose.ui.graphics.colorspace.b r0 = androidx.compose.ui.graphics.colorspace.j.a(r9)
            goto L13
        L12:
            r0 = r9
        L13:
            long r4 = r10.b
            boolean r1 = androidx.compose.ui.graphics.colorspace.j.f(r4, r2)
            if (r1 == 0) goto L20
            androidx.compose.ui.graphics.colorspace.b r1 = androidx.compose.ui.graphics.colorspace.j.a(r10)
            goto L21
        L20:
            r1 = r10
        L21:
            r4 = 3
            if (r11 != r4) goto L6c
            long r5 = r9.b
            boolean r11 = androidx.compose.ui.graphics.colorspace.j.f(r5, r2)
            long r5 = r10.b
            boolean r2 = androidx.compose.ui.graphics.colorspace.j.f(r5, r2)
            if (r11 == 0) goto L35
            if (r2 == 0) goto L35
            goto L6c
        L35:
            if (r11 != 0) goto L39
            if (r2 == 0) goto L6c
        L39:
            if (r11 == 0) goto L3c
            goto L3d
        L3c:
            r9 = r10
        L3d:
            androidx.compose.ui.graphics.colorspace.q r9 = (androidx.compose.ui.graphics.colorspace.q) r9
            androidx.compose.ui.graphics.colorspace.s r9 = r9.d
            float[] r3 = androidx.compose.ui.graphics.colorspace.j.e
            if (r11 == 0) goto L4a
            float[] r11 = r9.a()
            goto L4b
        L4a:
            r11 = r3
        L4b:
            if (r2 == 0) goto L51
            float[] r3 = r9.a()
        L51:
            r9 = 0
            r2 = r11[r9]
            r5 = r3[r9]
            float r2 = r2 / r5
            r5 = 1
            r6 = r11[r5]
            r7 = r3[r5]
            float r6 = r6 / r7
            r7 = 2
            r11 = r11[r7]
            r3 = r3[r7]
            float r11 = r11 / r3
            float[] r3 = new float[r4]
            r3[r9] = r2
            r3[r5] = r6
            r3[r7] = r11
            goto L6d
        L6c:
            r3 = 0
        L6d:
            r8.<init>(r10, r0, r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.colorspace.g.<init>(androidx.compose.ui.graphics.colorspace.b, androidx.compose.ui.graphics.colorspace.b, int):void");
    }

    public long a(long j) {
        float fH = w.h(j);
        float fG = w.g(j);
        float fE = w.e(j);
        float fD = w.d(j);
        b bVar = this.b;
        long jD = bVar.d(fH, fG, fE);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        float fE2 = bVar.e(fH, fG, fE);
        float[] fArr = this.d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fE2 *= fArr[2];
        }
        float f = fIntBitsToFloat;
        float f2 = fIntBitsToFloat2;
        return this.c.f(f, f2, fE2, fD, this.a);
    }

    public g(b bVar, b bVar2, b bVar3, float[] fArr) {
        this.a = bVar;
        this.b = bVar2;
        this.c = bVar3;
        this.d = fArr;
    }
}
