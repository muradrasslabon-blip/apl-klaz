package androidx.transition;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static void a(ImageView imageView, Matrix matrix) {
        imageView.animateTransform(matrix);
    }

    public static void b(Canvas canvas) {
        canvas.disableZ();
    }

    public static void c(Canvas canvas) {
        canvas.enableZ();
    }

    public static int d(ViewGroup viewGroup, int i) {
        return viewGroup.getChildDrawingOrder(i);
    }

    public static float e(View view) {
        return view.getTransitionAlpha();
    }

    public static void f(View view, Matrix matrix) {
        view.setAnimationMatrix(matrix);
    }

    public static void g(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    public static void h(View view, float f) {
        view.setTransitionAlpha(f);
    }

    public static void i(int i, View view) {
        view.setTransitionVisibility(i);
    }

    public static void j(ViewGroup viewGroup, boolean z) {
        viewGroup.suppressLayout(z);
    }

    public static void k(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    public static void l(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
