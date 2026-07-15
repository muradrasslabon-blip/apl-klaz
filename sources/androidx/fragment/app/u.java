package androidx.fragment.app;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class u extends n0 {
    public final /* synthetic */ n0 a;
    public final /* synthetic */ v b;

    public u(v vVar, n0 n0Var) {
        this.b = vVar;
        this.a = n0Var;
    }

    @Override // androidx.fragment.app.n0
    public final View b(int i) {
        n0 n0Var = this.a;
        return n0Var.c() ? n0Var.b(i) : this.b.onFindViewById(i);
    }

    @Override // androidx.fragment.app.n0
    public final boolean c() {
        return this.a.c() || this.b.onHasView();
    }
}
