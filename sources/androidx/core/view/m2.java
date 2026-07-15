package androidx.core.view;

import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m2 extends l2 {
    @Override // androidx.camera.core.impl.utils.executor.g
    public final void h0(boolean z) {
        if (!z) {
            x0(16);
            return;
        }
        Window window = this.c;
        window.clearFlags(134217728);
        window.addFlags(Integer.MIN_VALUE);
        w0(16);
    }
}
