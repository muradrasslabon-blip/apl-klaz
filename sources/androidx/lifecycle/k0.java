package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class k0 implements n0 {
    public final j0 a;
    public final n0 b;
    public int c = -1;

    public k0(j0 j0Var, n0 n0Var) {
        this.a = j0Var;
        this.b = n0Var;
    }

    @Override // androidx.lifecycle.n0
    public final void a(Object obj) {
        int i = this.c;
        int i2 = this.a.g;
        if (i != i2) {
            this.c = i2;
            this.b.a(obj);
        }
    }
}
