package androidx.swiperefreshlayout.widget;

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends Animation {
    public final /* synthetic */ int a;
    public final /* synthetic */ SwipeRefreshLayout b;

    public /* synthetic */ g(SwipeRefreshLayout swipeRefreshLayout, int i) {
        this.a = i;
        this.b = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        int i = this.a;
        SwipeRefreshLayout swipeRefreshLayout = this.b;
        switch (i) {
            case 0:
                swipeRefreshLayout.setAnimationProgress(f);
                break;
            case 1:
                swipeRefreshLayout.setAnimationProgress(1.0f - f);
                break;
            case 2:
                boolean z = swipeRefreshLayout.J;
                int iAbs = swipeRefreshLayout.z;
                if (!z) {
                    iAbs -= Math.abs(swipeRefreshLayout.y);
                }
                swipeRefreshLayout.setTargetOffsetTopAndBottom((swipeRefreshLayout.w + ((int) ((iAbs - r4) * f))) - swipeRefreshLayout.u.getTop());
                e eVar = swipeRefreshLayout.B;
                float f2 = 1.0f - f;
                d dVar = eVar.a;
                if (f2 != dVar.p) {
                    dVar.p = f2;
                }
                eVar.invalidateSelf();
                break;
            case 3:
                swipeRefreshLayout.k(f);
                break;
            default:
                float f3 = swipeRefreshLayout.x;
                swipeRefreshLayout.setAnimationProgress(((-f3) * f) + f3);
                swipeRefreshLayout.k(f);
                break;
        }
    }
}
