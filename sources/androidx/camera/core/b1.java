package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.Rational;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b1 {
    public Rational a;

    public final a1 a(float f, float f2, float f3) {
        PointF pointF;
        androidx.camera.view.q qVar = (androidx.camera.view.q) this;
        float[] fArr = {f, f2};
        synchronized (qVar) {
            try {
                Matrix matrix = qVar.d;
                if (matrix == null) {
                    pointF = androidx.camera.view.q.e;
                } else {
                    matrix.mapPoints(fArr);
                    pointF = new PointF(fArr[0], fArr[1]);
                }
            } finally {
            }
        }
        float f4 = pointF.x;
        float f5 = pointF.y;
        Rational rational = this.a;
        a1 a1Var = new a1();
        a1Var.a = f4;
        a1Var.b = f5;
        a1Var.c = f3;
        a1Var.d = rational;
        return a1Var;
    }
}
