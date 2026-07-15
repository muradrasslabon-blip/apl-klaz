package androidx.constraintlayout.motion.utils;

import android.view.View;
import androidx.camera.camera2.pipe.g1;
import androidx.camera.camera2.pipe.graph.x;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public androidx.constraintlayout.core.motion.utils.f a;
    public String b;
    public int c = 0;
    public String d = null;
    public int e = 0;
    public final ArrayList f = new ArrayList();

    public static g c(String str) {
        if (str.startsWith("CUSTOM")) {
            d dVar = new d();
            dVar.g = new float[1];
            return dVar;
        }
        switch (str) {
            case "rotationX":
                return new c(3);
            case "rotationY":
                return new c(4);
            case "translationX":
                return new c(7);
            case "translationY":
                return new c(8);
            case "translationZ":
                return new c(9);
            case "progress":
                f fVar = new f();
                fVar.g = false;
                return fVar;
            case "scaleX":
                return new c(5);
            case "scaleY":
                return new c(6);
            case "waveVariesBy":
                return new c(0);
            case "rotation":
                return new c(2);
            case "elevation":
                return new c(1);
            case "transitionPathRotate":
                return new e();
            case "alpha":
                return new c(0);
            case "waveOffset":
                return new c(0);
            default:
                return null;
        }
    }

    public final float a(float f) {
        androidx.constraintlayout.core.motion.utils.f fVar = this.a;
        com.akamai.botman.a aVar = (com.akamai.botman.a) fVar.i;
        double[] dArr = (double[]) fVar.g;
        if (aVar != null) {
            aVar.R(f, dArr);
        } else {
            dArr[0] = ((float[]) fVar.d)[0];
            dArr[1] = ((float[]) fVar.e)[0];
            dArr[2] = ((float[]) fVar.b)[0];
        }
        double[] dArr2 = (double[]) fVar.g;
        return (float) ((((x) fVar.a).t(f, dArr2[1]) * ((double[]) fVar.g)[2]) + dArr2[0]);
    }

    public final float b(float f) {
        char c;
        char c2;
        double d;
        double dSin;
        double d2;
        double dSignum;
        androidx.constraintlayout.core.motion.utils.f fVar = this.a;
        x xVar = (x) fVar.a;
        com.akamai.botman.a aVar = (com.akamai.botman.a) fVar.i;
        double[] dArr = (double[]) fVar.h;
        if (aVar != null) {
            double d3 = f;
            aVar.V(d3, dArr);
            ((com.akamai.botman.a) fVar.i).R(d3, (double[]) fVar.g);
        } else {
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
            dArr[2] = 0.0d;
        }
        double d4 = f;
        double dT = xVar.t(d4, ((double[]) fVar.g)[1]);
        double d5 = ((double[]) fVar.g)[1];
        double d6 = ((double[]) fVar.h)[1];
        double dO = xVar.o(d4) + d5;
        if (d4 <= 0.0d) {
            c = 2;
            c2 = 0;
            d = 0.0d;
        } else if (d4 >= 1.0d) {
            c = 2;
            c2 = 0;
            d = 1.0d;
        } else {
            int iBinarySearch = Arrays.binarySearch((double[]) xVar.e, d4);
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 1;
            }
            float[] fArr = (float[]) xVar.d;
            float f2 = fArr[iBinarySearch];
            int i = iBinarySearch - 1;
            float f3 = fArr[i];
            c = 2;
            float f4 = f2 - f3;
            c2 = 0;
            double d7 = f4;
            double[] dArr2 = (double[]) xVar.e;
            double d8 = dArr2[iBinarySearch];
            double d9 = dArr2[i];
            double d10 = d7 / (d8 - d9);
            d = (((double) f3) - (d10 * d9)) + (d4 * d10);
        }
        double d11 = d + d6;
        switch (xVar.b) {
            case 1:
                dSin = 0.0d;
                break;
            case 2:
                d2 = d11 * 4.0d;
                dSignum = Math.signum((((dO * 4.0d) + 3.0d) % 4.0d) - 2.0d);
                dSin = dSignum * d2;
                break;
            case 3:
                dSin = d11 * 2.0d;
                break;
            case 4:
                dSin = (-d11) * 2.0d;
                break;
            case 5:
                dSin = Math.sin(6.283185307179586d * dO) * (-6.283185307179586d) * d11;
                break;
            case 6:
                dSin = ((((dO * 4.0d) + 2.0d) % 4.0d) - 2.0d) * d11 * 4.0d;
                break;
            case 7:
                dSin = ((androidx.constraintlayout.core.motion.utils.i) xVar.f).U(dO % 1.0d);
                break;
            default:
                d2 = d11 * 6.283185307179586d;
                dSignum = Math.cos(6.283185307179586d * dO);
                dSin = dSignum * d2;
                break;
        }
        double[] dArr3 = (double[]) fVar.h;
        return (float) ((dSin * ((double[]) fVar.g)[c]) + (dT * dArr3[c]) + dArr3[c2]);
    }

    public abstract void e(View view, float f);

    public final void f() {
        int i;
        int i2;
        int i3;
        int i4;
        double d;
        int i5;
        ArrayList<androidx.constraintlayout.core.motion.utils.g> arrayList = this.f;
        int size = arrayList.size();
        if (size == 0) {
            return;
        }
        Collections.sort(arrayList, new androidx.camera.camera2.pipe.core.d(5));
        double[] dArr = new double[size];
        Class cls = Double.TYPE;
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) cls, size, 3);
        int i6 = this.c;
        String str = this.d;
        androidx.constraintlayout.core.motion.utils.f fVar = new androidx.constraintlayout.core.motion.utils.f();
        x xVar = new x(3);
        xVar.d = new float[0];
        xVar.e = new double[0];
        fVar.a = xVar;
        xVar.b = i6;
        if (str != null) {
            double[] dArr3 = new double[str.length() / 2];
            i3 = 3;
            int iIndexOf = str.indexOf(40) + 1;
            i4 = 0;
            i2 = 1;
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            int i7 = 0;
            d = 1.0d;
            while (iIndexOf2 != -1) {
                dArr3[i7] = Double.parseDouble(str.substring(iIndexOf, iIndexOf2).trim());
                iIndexOf = iIndexOf2 + 1;
                iIndexOf2 = str.indexOf(44, iIndexOf);
                i7++;
            }
            dArr3[i7] = Double.parseDouble(str.substring(iIndexOf, str.indexOf(41, iIndexOf)).trim());
            double[] dArrCopyOf = Arrays.copyOf(dArr3, i7 + 1);
            int length = (dArrCopyOf.length * 3) - 2;
            int length2 = dArrCopyOf.length - 1;
            double d2 = 1.0d / ((double) length2);
            double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, length, 1);
            double[] dArr5 = new double[length];
            i = 2;
            int i8 = 0;
            while (i8 < dArrCopyOf.length) {
                double d3 = dArrCopyOf[i8];
                int i9 = i8 + length2;
                dArr4[i9][0] = d3;
                double d4 = d2;
                double d5 = ((double) i8) * d4;
                dArr5[i9] = d5;
                if (i8 > 0) {
                    int i10 = (length2 * 2) + i8;
                    dArr4[i10][0] = d3 + 1.0d;
                    dArr5[i10] = d5 + 1.0d;
                    int i11 = i8 - 1;
                    dArr4[i11][0] = (d3 - 1.0d) - d4;
                    dArr5[i11] = (d5 - 1.0d) - d4;
                }
                i8++;
                d2 = d4;
            }
            xVar.f = new androidx.constraintlayout.core.motion.utils.i(dArr5, dArr4);
        } else {
            i = 2;
            i2 = 1;
            i3 = 3;
            i4 = 0;
            d = 1.0d;
        }
        fVar.b = new float[size];
        fVar.f = new double[size];
        fVar.c = new float[size];
        fVar.d = new float[size];
        fVar.e = new float[size];
        float[] fArr = new float[size];
        this.a = fVar;
        int i12 = i4;
        for (androidx.constraintlayout.core.motion.utils.g gVar : arrayList) {
            float f = gVar.d;
            dArr[i12] = ((double) f) * 0.01d;
            double[] dArr6 = dArr2[i12];
            float f2 = gVar.b;
            dArr6[i4] = f2;
            float f3 = gVar.c;
            dArr6[i2] = f3;
            float f4 = gVar.e;
            dArr6[i] = f4;
            androidx.constraintlayout.core.motion.utils.f fVar2 = this.a;
            ((double[]) fVar2.f)[i12] = ((double) gVar.a) / 100.0d;
            ((float[]) fVar2.c)[i12] = f;
            ((float[]) fVar2.d)[i12] = f3;
            ((float[]) fVar2.e)[i12] = f4;
            ((float[]) fVar2.b)[i12] = f2;
            i12++;
        }
        androidx.constraintlayout.core.motion.utils.f fVar3 = this.a;
        float[] fArr2 = (float[]) fVar3.c;
        x xVar2 = (x) fVar3.a;
        double[] dArr7 = (double[]) fVar3.f;
        int length3 = dArr7.length;
        int i13 = i;
        int[] iArr = new int[i13];
        iArr[i2] = i3;
        iArr[i4] = length3;
        double[][] dArr8 = (double[][]) Array.newInstance((Class<?>) cls, iArr);
        float[] fArr3 = (float[]) fVar3.b;
        fVar3.g = new double[fArr3.length + i13];
        fVar3.h = new double[fArr3.length + i13];
        double d6 = 0.0d;
        if (dArr7[i4] > 0.0d) {
            xVar2.g(0.0d, fArr2[i4]);
        }
        int length4 = dArr7.length - 1;
        if (dArr7[length4] < d) {
            xVar2.g(d, fArr2[length4]);
        }
        for (int i14 = i4; i14 < dArr8.length; i14++) {
            double[] dArr9 = dArr8[i14];
            dArr9[i4] = ((float[]) fVar3.d)[i14];
            dArr9[i2] = ((float[]) fVar3.e)[i14];
            dArr9[2] = fArr3[i14];
            xVar2.g(dArr7[i14], fArr2[i14]);
        }
        double d7 = 0.0d;
        int i15 = i4;
        while (true) {
            float[] fArr4 = (float[]) xVar2.d;
            if (i15 >= fArr4.length) {
                break;
            }
            d7 += (double) fArr4[i15];
            i15++;
        }
        double d8 = 0.0d;
        int i16 = i2;
        while (true) {
            float[] fArr5 = (float[]) xVar2.d;
            if (i16 >= fArr5.length) {
                break;
            }
            int i17 = i16 - 1;
            float f5 = (fArr5[i17] + fArr5[i16]) / 2.0f;
            double[] dArr10 = (double[]) xVar2.e;
            d8 = ((dArr10[i16] - dArr10[i17]) * ((double) f5)) + d8;
            i16++;
        }
        int i18 = i4;
        while (true) {
            float[] fArr6 = (float[]) xVar2.d;
            if (i18 >= fArr6.length) {
                break;
            }
            fArr6[i18] = fArr6[i18] * ((float) (d7 / d8));
            i18++;
            d6 = d6;
        }
        ((double[]) xVar2.c)[i4] = d6;
        int i19 = i2;
        while (true) {
            float[] fArr7 = (float[]) xVar2.d;
            if (i19 >= fArr7.length) {
                break;
            }
            int i20 = i19 - 1;
            float f6 = (fArr7[i20] + fArr7[i19]) / 2.0f;
            double[] dArr11 = (double[]) xVar2.e;
            double d9 = dArr11[i19] - dArr11[i20];
            double[] dArr12 = (double[]) xVar2.c;
            dArr12[i19] = (d9 * ((double) f6)) + dArr12[i20];
            i19++;
        }
        if (dArr7.length > i2) {
            i5 = i4;
            fVar3.i = com.akamai.botman.a.F(i5, dArr7, dArr8);
        } else {
            i5 = i4;
            fVar3.i = null;
        }
        com.akamai.botman.a.F(i5, dArr, dArr2);
    }

    public final String toString() {
        String string = this.b;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (androidx.constraintlayout.core.motion.utils.g gVar : this.f) {
            StringBuilder sbV = g1.v(string, "[");
            sbV.append(gVar.a);
            sbV.append(" , ");
            sbV.append(decimalFormat.format(gVar.b));
            sbV.append("] ");
            string = sbV.toString();
        }
        return string;
    }

    public void d(androidx.constraintlayout.widget.b bVar) {
    }
}
