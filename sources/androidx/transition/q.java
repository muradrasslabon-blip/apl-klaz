package androidx.transition;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class q extends e0 {
    public final /* synthetic */ int u;
    public final /* synthetic */ Rect v;

    public /* synthetic */ q(int i, Rect rect) {
        this.u = i;
        this.v = rect;
    }

    @Override // androidx.transition.e0
    public final Rect i() {
        int i = this.u;
        Rect rect = this.v;
        switch (i) {
            case 0:
                break;
            default:
                if (rect.isEmpty()) {
                }
                break;
        }
        return rect;
    }
}
