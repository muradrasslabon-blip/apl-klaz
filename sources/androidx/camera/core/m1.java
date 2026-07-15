package androidx.camera.core;

import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m1 extends f0 {
    public final Object d;
    public final u0 e;
    public final int f;
    public final int g;

    public m1(w0 w0Var, Size size, u0 u0Var) {
        super(w0Var);
        this.d = new Object();
        if (size == null) {
            this.f = this.b.getWidth();
            this.g = this.b.getHeight();
        } else {
            this.f = size.getWidth();
            this.g = size.getHeight();
        }
        this.e = u0Var;
    }

    @Override // androidx.camera.core.f0, androidx.camera.core.w0
    public final int getHeight() {
        return this.g;
    }

    @Override // androidx.camera.core.f0, androidx.camera.core.w0
    public final int getWidth() {
        return this.f;
    }

    @Override // androidx.camera.core.f0, androidx.camera.core.w0
    public final u0 t0() {
        return this.e;
    }
}
