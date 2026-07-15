package androidx.camera.core.streamsharing;

import androidx.camera.core.impl.g0;
import androidx.camera.core.impl.g1;
import androidx.camera.core.impl.utils.t;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends g1 {
    public final String b;
    public int c;

    public h(g0 g0Var) {
        super(g0Var);
        this.b = "virtual-" + g0Var.f() + "-" + UUID.randomUUID().toString();
    }

    @Override // androidx.camera.core.impl.g1, androidx.camera.core.p
    public final int M(int i) {
        return t.k(super.M(i) - this.c);
    }

    @Override // androidx.camera.core.impl.g1, androidx.camera.core.p
    public final int c() {
        return M(0);
    }

    @Override // androidx.camera.core.impl.g1, androidx.camera.core.impl.g0
    public final String f() {
        return this.b;
    }
}
