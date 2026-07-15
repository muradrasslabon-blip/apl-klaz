package androidx.core.view;

import android.view.View;
import android.view.WindowInsetsAnimation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class o1 extends p1 {
    public final WindowInsetsAnimation e;

    public o1(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static androidx.core.graphics.d f(WindowInsetsAnimation.Bounds bounds) {
        return androidx.core.graphics.d.d(bounds.getUpperBound());
    }

    public static androidx.core.graphics.d g(WindowInsetsAnimation.Bounds bounds) {
        return androidx.core.graphics.d.d(bounds.getLowerBound());
    }

    public static void h(View view, WindowInsetsAnimationCompat$Callback windowInsetsAnimationCompat$Callback) {
        view.setWindowInsetsAnimationCallback(windowInsetsAnimationCompat$Callback != null ? new n1(windowInsetsAnimationCompat$Callback) : null);
    }

    @Override // androidx.core.view.p1
    public final float a() {
        return this.e.getAlpha();
    }

    @Override // androidx.core.view.p1
    public final long b() {
        return this.e.getDurationMillis();
    }

    @Override // androidx.core.view.p1
    public final float c() {
        return this.e.getInterpolatedFraction();
    }

    @Override // androidx.core.view.p1
    public final int d() {
        return this.e.getTypeMask();
    }

    @Override // androidx.core.view.p1
    public final void e(float f) {
        this.e.setFraction(f);
    }
}
