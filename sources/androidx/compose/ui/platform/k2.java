package androidx.compose.ui.platform;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class k2 implements androidx.compose.ui.node.q1 {
    public final int a;
    public final List b;
    public Float c = null;
    public Float d = null;
    public androidx.compose.ui.semantics.m e = null;
    public androidx.compose.ui.semantics.m f = null;

    public k2(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override // androidx.compose.ui.node.q1
    public final boolean l0() {
        return this.b.contains(this);
    }
}
