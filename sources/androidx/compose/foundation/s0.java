package androidx.compose.foundation;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class s0 extends g2 {
    @Override // androidx.compose.foundation.g2
    public final androidx.compose.runtime.collection.b e1() {
        androidx.compose.runtime.collection.b bVar = new androidx.compose.runtime.collection.b(new Rect[16], 0);
        bVar.d(bVar.c, androidx.compose.ui.node.l.x(this).getSystemGestureExclusionRects());
        return bVar;
    }

    @Override // androidx.compose.foundation.g2
    public final void f1(androidx.compose.runtime.collection.b bVar) {
        androidx.compose.ui.node.l.x(this).setSystemGestureExclusionRects(bVar.f());
    }
}
