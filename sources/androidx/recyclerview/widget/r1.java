package androidx.recyclerview.widget;

import android.util.SparseArray;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class r1 {
    public SparseArray a;
    public int b;
    public Set c;

    public final q1 a(int i) {
        SparseArray sparseArray = this.a;
        q1 q1Var = (q1) sparseArray.get(i);
        if (q1Var != null) {
            return q1Var;
        }
        q1 q1Var2 = new q1();
        sparseArray.put(i, q1Var2);
        return q1Var2;
    }
}
