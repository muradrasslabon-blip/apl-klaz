package androidx.compose.runtime;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o1 {
    public final v0 a;

    public o1(Function0 function0) {
        this.a = new v0(function0);
    }

    public abstract androidx.appcompat.widget.v a(Object obj);

    public b3 b() {
        return this.a;
    }

    public final b3 c(androidx.appcompat.widget.v vVar, b3 b3Var) {
        b3 b3Var2 = null;
        b3Var2 = null;
        b3Var2 = null;
        b3Var2 = null;
        b3Var2 = null;
        b3Var2 = null;
        if (b3Var instanceof l0) {
            if (vVar.d) {
                l0 l0Var = (l0) b3Var;
                ((o2) l0Var.a).setValue(vVar.c());
                b3Var2 = l0Var;
            }
        } else if (b3Var instanceof a3) {
            if ((vVar.c || vVar.b != null) && !vVar.d) {
                a3 a3Var = (a3) b3Var;
                if (kotlin.jvm.internal.n.d(vVar.c(), a3Var.a)) {
                    b3Var2 = a3Var;
                }
            }
        } else if (b3Var instanceof e0) {
            vVar.getClass();
        }
        if (b3Var2 != null) {
            return b3Var2;
        }
        if (!vVar.d) {
            return new a3(vVar.c());
        }
        Object obj = vVar.b;
        p2 p2Var = (p2) vVar.a;
        if (p2Var == null) {
            p2Var = g.g;
        }
        return new l0(new ParcelableSnapshotMutableState(obj, p2Var));
    }
}
