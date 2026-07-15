package androidx.compose.ui.platform;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class x implements androidx.compose.ui.semantics.d0 {
    public boolean a;
    public final /* synthetic */ androidx.compose.ui.graphics.t0 b;

    public x(androidx.compose.ui.graphics.t0 t0Var) {
        this.b = t0Var;
    }

    @Override // androidx.compose.ui.semantics.d0
    public final void b(androidx.compose.ui.semantics.c0 c0Var, Object obj) {
        if (obj == this.b) {
            this.a = true;
        }
    }
}
