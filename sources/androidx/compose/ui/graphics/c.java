package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements u {
    public Canvas a = d.a;
    public Rect b;
    public Rect c;

    @Override // androidx.compose.ui.graphics.u
    public final void a(j jVar) {
        Canvas canvas = this.a;
        if (jVar instanceof j) {
            canvas.clipPath(jVar.a, Region.Op.INTERSECT);
        } else {
            UjDApXYJO.a.i("Unable to obtain android.graphics.Path");
        }
    }

    @Override // androidx.compose.ui.graphics.u
    public final void b(float f, float f2) {
        this.a.scale(f, f2);
    }

    @Override // androidx.compose.ui.graphics.u
    public final void d(float f, float f2, float f3, float f4, float f5, float f6, androidx.camera.camera2.pipe.graph.x xVar) {
        this.a.drawArc(f, f2, f3, f4, f5, f6, false, (Paint) xVar.d);
    }

    @Override // androidx.compose.ui.graphics.u
    public final void e(float f, float f2, float f3, float f4, int i) {
        this.a.clipRect(f, f2, f3, f4, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // androidx.compose.ui.graphics.u
    public final void f(float f, float f2) {
        this.a.translate(f, f2);
    }

    @Override // androidx.compose.ui.graphics.u
    public final void g() {
        this.a.restore();
    }

    @Override // androidx.compose.ui.graphics.u
    public final void h() {
        d0.n(this.a, true);
    }

    @Override // androidx.compose.ui.graphics.u
    public final void i(float f) {
        this.a.rotate(f);
    }

    @Override // androidx.compose.ui.graphics.u
    public final void j(float f, float f2, float f3, float f4, float f5, float f6, androidx.camera.camera2.pipe.graph.x xVar) {
        this.a.drawRoundRect(f, f2, f3, f4, f5, f6, (Paint) xVar.d);
    }

    @Override // androidx.compose.ui.graphics.u
    public final void k(g gVar, long j, androidx.camera.camera2.pipe.graph.x xVar) {
        this.a.drawBitmap(h.a(gVar), Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), (Paint) xVar.d);
    }

    @Override // androidx.compose.ui.graphics.u
    public final void l(g gVar, long j, long j2, long j3, androidx.camera.camera2.pipe.graph.x xVar) {
        if (this.b == null) {
            this.b = new Rect();
            this.c = new Rect();
        }
        Canvas canvas = this.a;
        Bitmap bitmapA = h.a(gVar);
        Rect rect = this.b;
        rect.getClass();
        int i = (int) (j >> 32);
        rect.left = i;
        int i2 = (int) (j & 4294967295L);
        rect.top = i2;
        rect.right = i + ((int) (j2 >> 32));
        rect.bottom = i2 + ((int) (j2 & 4294967295L));
        Rect rect2 = this.c;
        rect2.getClass();
        rect2.left = 0;
        rect2.top = 0;
        rect2.right = (int) (j3 >> 32);
        rect2.bottom = (int) (j3 & 4294967295L);
        canvas.drawBitmap(bitmapA, rect, rect2, (Paint) xVar.d);
    }

    @Override // androidx.compose.ui.graphics.u
    public final void m(long j, long j2, androidx.camera.camera2.pipe.graph.x xVar) {
        this.a.drawLine(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), (Paint) xVar.d);
    }

    @Override // androidx.compose.ui.graphics.u
    public final void n() {
        this.a.save();
    }

    @Override // androidx.compose.ui.graphics.u
    public final void o() {
        d0.n(this.a, false);
    }

    @Override // androidx.compose.ui.graphics.u
    public final void p(float[] fArr) {
        if (d0.r(fArr)) {
            return;
        }
        Matrix matrix = new Matrix();
        d0.u(matrix, fArr);
        this.a.concat(matrix);
    }

    @Override // androidx.compose.ui.graphics.u
    public final void q(androidx.compose.ui.geometry.c cVar, androidx.camera.camera2.pipe.graph.x xVar) {
        this.a.saveLayer(cVar.a, cVar.b, cVar.c, cVar.d, (Paint) xVar.d, 31);
    }

    @Override // androidx.compose.ui.graphics.u
    public final void r(j jVar, androidx.camera.camera2.pipe.graph.x xVar) {
        Canvas canvas = this.a;
        if (jVar instanceof j) {
            canvas.drawPath(jVar.a, (Paint) xVar.d);
        } else {
            UjDApXYJO.a.i("Unable to obtain android.graphics.Path");
        }
    }

    @Override // androidx.compose.ui.graphics.u
    public final void s(float f, float f2, float f3, float f4, androidx.camera.camera2.pipe.graph.x xVar) {
        this.a.drawRect(f, f2, f3, f4, (Paint) xVar.d);
    }

    @Override // androidx.compose.ui.graphics.u
    public final void t(float f, long j, androidx.camera.camera2.pipe.graph.x xVar) {
        this.a.drawCircle(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), f, (Paint) xVar.d);
    }
}
