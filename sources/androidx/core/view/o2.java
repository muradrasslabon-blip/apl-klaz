package androidx.core.view;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class o2 extends n2 {
    @Override // androidx.core.view.n2, androidx.camera.core.impl.utils.executor.g
    public final boolean W() {
        return (this.c.getSystemBarsAppearance() & 8) != 0;
    }

    @Override // androidx.core.view.n2, androidx.camera.core.impl.utils.executor.g
    public final void h0(boolean z) {
        this.c.setSystemBarsAppearance(z ? 16 : 0, 16);
    }

    @Override // androidx.core.view.n2, androidx.camera.core.impl.utils.executor.g
    public final void i0(boolean z) {
        this.c.setSystemBarsAppearance(z ? 8 : 0, 8);
    }

    @Override // androidx.core.view.n2, androidx.camera.core.impl.utils.executor.g
    public final void k0(int i) {
        this.c.setSystemBarsBehavior(i);
    }
}
