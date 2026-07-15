package androidx.loader.app;

import androidx.collection.b1;
import androidx.lifecycle.k1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class e extends k1 {
    public static final d d = new d();
    public final b1 b = new b1(0);
    public boolean c = false;

    @Override // androidx.lifecycle.k1
    public final void g6() {
        b1 b1Var = this.b;
        int iF = b1Var.f();
        for (int i = 0; i < iF; i++) {
            ((b) b1Var.g(i)).l(true);
        }
        int i2 = b1Var.d;
        Object[] objArr = b1Var.c;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = null;
        }
        b1Var.d = 0;
        b1Var.a = false;
    }
}
