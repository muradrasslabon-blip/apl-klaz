package androidx.compose.ui.graphics;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    public final Path a;
    public RectF b;
    public float[] c;
    public Matrix d;

    public j(Path path) {
        this.a = path;
    }

    public static void c(j jVar, androidx.compose.ui.geometry.c cVar) {
        Path.Direction direction;
        n0 n0Var = n0.CounterClockwise;
        jVar.getClass();
        float f = cVar.a;
        float f2 = cVar.d;
        float f3 = cVar.c;
        float f4 = cVar.b;
        if (Float.isNaN(f) || Float.isNaN(f4) || Float.isNaN(f3) || Float.isNaN(f2)) {
            n.b("Invalid rectangle, make sure no value is NaN");
        }
        if (jVar.b == null) {
            jVar.b = new RectF();
        }
        RectF rectF = jVar.b;
        rectF.getClass();
        rectF.set(f, f4, f3, f2);
        Path path = jVar.a;
        RectF rectF2 = jVar.b;
        rectF2.getClass();
        int i = m.a[n0Var.ordinal()];
        if (i == 1) {
            direction = Path.Direction.CCW;
        } else {
            if (i != 2) {
                androidx.transition.l0.r();
                return;
            }
            direction = Path.Direction.CW;
        }
        path.addRect(rectF2, direction);
    }

    public static void d(j jVar, androidx.compose.ui.geometry.d dVar) {
        Path.Direction direction;
        n0 n0Var = n0.CounterClockwise;
        if (jVar.b == null) {
            jVar.b = new RectF();
        }
        RectF rectF = jVar.b;
        rectF.getClass();
        float f = dVar.a;
        long j = dVar.h;
        long j2 = dVar.g;
        long j3 = dVar.f;
        long j4 = dVar.e;
        rectF.set(f, dVar.b, dVar.c, dVar.d);
        if (jVar.c == null) {
            jVar.c = new float[8];
        }
        float[] fArr = jVar.c;
        fArr.getClass();
        fArr[0] = Float.intBitsToFloat((int) (j4 >> 32));
        fArr[1] = Float.intBitsToFloat((int) (j4 & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (j3 >> 32));
        fArr[3] = Float.intBitsToFloat((int) (j3 & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (j2 >> 32));
        fArr[5] = Float.intBitsToFloat((int) (j2 & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (j >> 32));
        fArr[7] = Float.intBitsToFloat((int) (j & 4294967295L));
        Path path = jVar.a;
        RectF rectF2 = jVar.b;
        rectF2.getClass();
        float[] fArr2 = jVar.c;
        fArr2.getClass();
        int i = m.a[n0Var.ordinal()];
        if (i == 1) {
            direction = Path.Direction.CCW;
        } else {
            if (i != 2) {
                androidx.transition.l0.r();
                return;
            }
            direction = Path.Direction.CW;
        }
        path.addRoundRect(rectF2, fArr2, direction);
    }

    public final void a(j jVar, long j) {
        if (!(jVar instanceof j)) {
            UjDApXYJO.a.i("Unable to obtain android.graphics.Path");
            return;
        }
        this.a.addPath(jVar.a, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    public final void e() {
        this.a.close();
    }

    public final androidx.compose.ui.geometry.c f() {
        if (this.b == null) {
            this.b = new RectF();
        }
        RectF rectF = this.b;
        rectF.getClass();
        this.a.computeBounds(rectF, true);
        return new androidx.compose.ui.geometry.c(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final void g(float f, float f2) {
        this.a.lineTo(f, f2);
    }

    public final void h(float f, float f2) {
        this.a.moveTo(f, f2);
    }

    public final boolean i(j jVar, j jVar2, int i) {
        Path.Op op = i == 0 ? Path.Op.DIFFERENCE : i == 1 ? Path.Op.INTERSECT : i == 4 ? Path.Op.REVERSE_DIFFERENCE : i == 2 ? Path.Op.UNION : Path.Op.XOR;
        if (!(jVar instanceof j)) {
            UjDApXYJO.a.i("Unable to obtain android.graphics.Path");
            return false;
        }
        Path path = jVar.a;
        if (jVar2 instanceof j) {
            return this.a.op(path, jVar2.a, op);
        }
        UjDApXYJO.a.i("Unable to obtain android.graphics.Path");
        return false;
    }

    public final void j(float f, float f2, float f3, float f4) {
        this.a.quadTo(f, f2, f3, f4);
    }

    public final void k() {
        this.a.reset();
    }

    public final void l(int i) {
        this.a.setFillType(i == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }

    public final void m(long j) {
        Matrix matrix = this.d;
        if (matrix == null) {
            this.d = new Matrix();
        } else {
            matrix.reset();
        }
        Matrix matrix2 = this.d;
        matrix2.getClass();
        matrix2.setTranslate(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        Matrix matrix3 = this.d;
        matrix3.getClass();
        this.a.transform(matrix3);
    }
}
