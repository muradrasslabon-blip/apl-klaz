package androidx.camera.core.impl;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f2 implements g2 {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final g2 b;

    public f2(g2 g2Var) {
        this.b = g2Var;
    }

    @Override // androidx.camera.core.impl.g2
    public final void a(j2 j2Var, h2 h2Var) {
        if (this.a.get()) {
            return;
        }
        this.b.a(j2Var, h2Var);
    }

    public final void b() {
        this.a.set(true);
    }
}
