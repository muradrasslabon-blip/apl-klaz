package androidx.compose.foundation;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class n0 extends androidx.compose.ui.q implements androidx.compose.ui.node.o {
    public final androidx.compose.foundation.interaction.k o;
    public boolean p;
    public boolean q;
    public boolean r;

    public n0(androidx.compose.foundation.interaction.k kVar) {
        this.o = kVar;
    }

    @Override // androidx.compose.ui.node.o
    public final void O(androidx.compose.ui.node.i0 i0Var) {
        i0Var.a();
        androidx.compose.ui.graphics.drawscope.b bVar = i0Var.a;
        if (this.p) {
            androidx.compose.ui.graphics.drawscope.d.C(i0Var, androidx.compose.ui.graphics.w.b(androidx.compose.ui.graphics.w.b, 0.3f), 0L, bVar.f(), BitmapDescriptorFactory.HUE_RED, null, 122);
        } else if (this.q || this.r) {
            androidx.compose.ui.graphics.drawscope.d.C(i0Var, androidx.compose.ui.graphics.w.b(androidx.compose.ui.graphics.w.b, 0.1f), 0L, bVar.f(), BitmapDescriptorFactory.HUE_RED, null, 122);
        }
    }

    @Override // androidx.compose.ui.q
    public final void W0() {
        kotlinx.coroutines.b0.w(S0(), null, null, new androidx.camera.camera2.adapter.f0(this, (Continuation) null, 15), 3);
    }
}
