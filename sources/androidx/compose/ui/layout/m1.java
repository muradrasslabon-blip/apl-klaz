package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m1 extends androidx.compose.ui.q implements androidx.compose.ui.node.w {
    public Function1 o;
    public long p;

    @Override // androidx.compose.ui.q
    public final boolean T0() {
        return true;
    }

    @Override // androidx.compose.ui.node.w
    public final void o(long j) {
        if (androidx.compose.ui.unit.l.a(this.p, j)) {
            return;
        }
        this.o.invoke(new androidx.compose.ui.unit.l(j));
        this.p = j;
    }
}
