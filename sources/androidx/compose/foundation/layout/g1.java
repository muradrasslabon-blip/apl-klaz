package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g1 extends androidx.compose.ui.q implements androidx.compose.ui.node.d2 {
    public d3 o;
    public d3 p;

    public g1() {
        p0 p0Var = b.k;
        this.o = p0Var;
        this.p = p0Var;
    }

    @Override // androidx.compose.ui.q
    public void W0() {
        androidx.compose.ui.node.l.y(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new f1(this, 1));
        f1();
    }

    @Override // androidx.compose.ui.q
    public void X0() {
        this.p = this.o;
        androidx.compose.ui.node.l.A(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new f1(this, 0));
    }

    @Override // androidx.compose.ui.q
    public final void Y0() {
        this.o = b.k;
    }

    public abstract d3 e1(d3 d3Var);

    public void f1() {
        this.p = e1(this.o);
        androidx.compose.ui.node.l.A(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new f1(this, 0));
    }

    @Override // androidx.compose.ui.node.d2
    public final Object m() {
        return "androidx.compose.foundation.layout.ConsumedInsetsProvider";
    }
}
