package androidx.emoji2.text;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class u {
    public final SparseArray a;
    public x b;

    public u(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(x xVar, int i, int i2) {
        int iA = xVar.a(i);
        SparseArray sparseArray = this.a;
        u uVar = sparseArray == null ? null : (u) sparseArray.get(iA);
        if (uVar == null) {
            uVar = new u(1);
            sparseArray.put(xVar.a(i), uVar);
        }
        if (i2 > i) {
            uVar.a(xVar, i + 1, i2);
        } else {
            uVar.b = xVar;
        }
    }
}
