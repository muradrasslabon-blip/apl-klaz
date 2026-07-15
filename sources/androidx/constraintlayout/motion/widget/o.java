package androidx.constraintlayout.motion.widget;

import android.view.animation.Interpolator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements Interpolator {
    public final /* synthetic */ int a;
    public final /* synthetic */ androidx.constraintlayout.core.motion.utils.e b;

    public /* synthetic */ o(androidx.constraintlayout.core.motion.utils.e eVar, int i) {
        this.a = i;
        this.b = eVar;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        double dA;
        switch (this.a) {
            case 0:
                dA = this.b.a(f);
                break;
            case 1:
                dA = this.b.a(f);
                break;
            default:
                dA = this.b.a(f);
                break;
        }
        return (float) dA;
    }
}
