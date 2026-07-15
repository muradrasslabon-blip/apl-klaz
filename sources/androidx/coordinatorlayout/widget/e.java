package androidx.coordinatorlayout.widget;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.transition.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ e(ViewGroup viewGroup, int i) {
        this.a = i;
        this.b = viewGroup;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view;
        int i = this.a;
        ViewGroup viewGroup = this.b;
        switch (i) {
            case 0:
                ((CoordinatorLayout) viewGroup).u(0);
                break;
            default:
                x xVar = (x) viewGroup;
                xVar.postInvalidateOnAnimation();
                ViewGroup viewGroup2 = xVar.a;
                if (viewGroup2 != null && (view = xVar.b) != null) {
                    viewGroup2.endViewTransition(view);
                    xVar.a.postInvalidateOnAnimation();
                    xVar.a = null;
                    xVar.b = null;
                }
                break;
        }
        return true;
    }
}
