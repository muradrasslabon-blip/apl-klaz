package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class t {
    public final b0[] a = new b0[4];
    public final Matrix[] b = new Matrix[4];
    public final Matrix[] c = new Matrix[4];
    public final PointF d = new PointF();
    public final Path e = new Path();
    public final Path f = new Path();
    public final b0 g = new b0();
    public final float[] h = new float[2];
    public final float[] i = new float[2];
    public final Path j = new Path();
    public final Path k = new Path();
    public final boolean l = true;

    public t() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new b0();
            this.b[i] = new Matrix();
            this.c[i] = new Matrix();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(r rVar, float[] fArr, float f, RectF rectF, com.adyen.checkout.components.core.internal.provider.b bVar, Path path) {
        Matrix[] matrixArr;
        float[] fArr2;
        int i;
        b0[] b0VarArr;
        char c;
        Matrix[] matrixArr2;
        char c2;
        int i2;
        path.rewind();
        Path path2 = this.e;
        path2.rewind();
        Path path3 = this.f;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i3 = 0;
        while (true) {
            matrixArr = this.c;
            fArr2 = this.h;
            b0VarArr = this.a;
            c = 0;
            matrixArr2 = this.b;
            if (i3 >= 4) {
                break;
            }
            d cVar = fArr == null ? i3 != 1 ? i3 != 2 ? i3 != 3 ? rVar.f : rVar.e : rVar.h : rVar.g : new c(fArr[i3]);
            com.adyen.checkout.components.core.internal.util.a aVar = i3 != 1 ? i3 != 2 ? i3 != 3 ? rVar.b : rVar.a : rVar.d : rVar.c;
            b0 b0Var = b0VarArr[i3];
            aVar.getClass();
            aVar.y(b0Var, f, cVar.a(rectF));
            int i4 = i3 + 1;
            float f2 = (i4 % 4) * 90;
            matrixArr2[i3].reset();
            PointF pointF = this.d;
            if (i3 == 1) {
                i2 = i3;
                pointF.set(rectF.right, rectF.bottom);
            } else if (i3 == 2) {
                i2 = i3;
                pointF.set(rectF.left, rectF.bottom);
            } else if (i3 != 3) {
                i2 = i3;
                pointF.set(rectF.right, rectF.top);
            } else {
                i2 = i3;
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i2].setTranslate(pointF.x, pointF.y);
            matrixArr2[i2].preRotate(f2);
            b0 b0Var2 = b0VarArr[i2];
            fArr2[0] = b0Var2.c;
            fArr2[1] = b0Var2.d;
            matrixArr2[i2].mapPoints(fArr2);
            matrixArr[i2].reset();
            matrixArr[i2].setTranslate(fArr2[0], fArr2[1]);
            matrixArr[i2].preRotate(f2);
            i3 = i4;
        }
        char c3 = 1;
        int i5 = 0;
        for (i = 4; i5 < i; i = 4) {
            b0 b0Var3 = b0VarArr[i5];
            fArr2[c] = b0Var3.a;
            fArr2[c3] = b0Var3.b;
            matrixArr2[i5].mapPoints(fArr2);
            if (i5 == 0) {
                path.moveTo(fArr2[c], fArr2[c3]);
            } else {
                path.lineTo(fArr2[c], fArr2[c3]);
            }
            b0VarArr[i5].c(matrixArr2[i5], path);
            if (bVar != null) {
                b0 b0Var4 = b0VarArr[i5];
                Matrix matrix = matrixArr2[i5];
                j jVar = (j) bVar.a;
                BitSet bitSet = jVar.e;
                b0Var4.getClass();
                bitSet.set(i5, (boolean) c);
                a0[] a0VarArr = jVar.c;
                b0Var4.b(b0Var4.f);
                a0VarArr[i5] = new u(new ArrayList(b0Var4.h), new Matrix(matrix));
            }
            int i6 = i5 + 1;
            int i7 = i6 % 4;
            b0 b0Var5 = b0VarArr[i5];
            fArr2[0] = b0Var5.c;
            fArr2[1] = b0Var5.d;
            matrixArr2[i5].mapPoints(fArr2);
            b0 b0Var6 = b0VarArr[i7];
            float f3 = b0Var6.a;
            float[] fArr3 = this.i;
            fArr3[0] = f3;
            fArr3[1] = b0Var6.b;
            matrixArr2[i7].mapPoints(fArr3);
            b0[] b0VarArr2 = b0VarArr;
            float fMax = Math.max(((float) Math.hypot(fArr2[0] - fArr3[0], fArr2[1] - fArr3[1])) - 0.001f, BitmapDescriptorFactory.HUE_RED);
            b0 b0Var7 = b0VarArr2[i5];
            fArr2[0] = b0Var7.c;
            fArr2[1] = b0Var7.d;
            matrixArr2[i5].mapPoints(fArr2);
            float fAbs = (i5 == 1 || i5 == 3) ? Math.abs(rectF.centerX() - fArr2[0]) : Math.abs(rectF.centerY() - fArr2[1]);
            b0 b0Var8 = this.g;
            b0Var8.e(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 270.0f, BitmapDescriptorFactory.HUE_RED);
            f fVar = i5 != 1 ? i5 != 2 ? i5 != 3 ? rVar.j : rVar.i : rVar.l : rVar.k;
            fVar.i(fMax, fAbs, f, b0Var8);
            Path path4 = this.j;
            path4.reset();
            b0Var8.c(matrixArr[i5], path4);
            if (this.l && (fVar.h() || b(path4, i5) || b(path4, i7))) {
                path4.op(path4, path3, Path.Op.DIFFERENCE);
                fArr2[0] = b0Var8.a;
                c3 = 1;
                fArr2[1] = b0Var8.b;
                matrixArr[i5].mapPoints(fArr2);
                path2.moveTo(fArr2[0], fArr2[1]);
                b0Var8.c(matrixArr[i5], path2);
            } else {
                c3 = 1;
                b0Var8.c(matrixArr[i5], path);
            }
            if (bVar != null) {
                Matrix matrix2 = matrixArr[i5];
                j jVar2 = (j) bVar.a;
                c2 = 0;
                jVar2.e.set(i5 + 4, false);
                a0[] a0VarArr2 = jVar2.d;
                b0Var8.b(b0Var8.f);
                a0VarArr2[i5] = new u(new ArrayList(b0Var8.h), new Matrix(matrix2));
            } else {
                c2 = 0;
            }
            i5 = i6;
            c = c2;
            b0VarArr = b0VarArr2;
        }
        path.close();
        path2.close();
        if (path2.isEmpty()) {
            return;
        }
        path.op(path2, Path.Op.UNION);
    }

    public final boolean b(Path path, int i) {
        Path path2 = this.k;
        path2.reset();
        this.a[i].c(this.b[i], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }
}
