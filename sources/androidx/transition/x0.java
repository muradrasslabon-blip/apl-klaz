package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class x0 extends w0 {
    @Override // androidx.transition.e0
    public final float g(View view) {
        return view.getTransitionAlpha();
    }

    @Override // androidx.transition.e0
    public final void j(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // androidx.transition.w0
    public final void l(View view, Matrix matrix) {
        view.setAnimationMatrix(matrix);
    }

    @Override // androidx.transition.w0
    public final void m(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // androidx.transition.w0
    public final void n(int i, View view) {
        view.setTransitionVisibility(i);
    }

    @Override // androidx.transition.w0
    public final void o(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // androidx.transition.w0
    public final void p(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
