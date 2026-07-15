package androidx.core.view;

import android.os.Build;
import android.view.animation.Interpolator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class q1 {
    public p1 a;

    public q1(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new o1(m1.b(i, interpolator, j));
        } else {
            this.a = new l1(i, interpolator, j);
        }
    }
}
