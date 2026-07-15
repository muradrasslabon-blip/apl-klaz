package androidx.compose.foundation.text.selection;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d0 {
    public final /* synthetic */ int a;

    public final c0 a(u0 u0Var) {
        b0 b0VarK;
        b0 b0VarK2;
        switch (this.a) {
            case 0:
                return new c0(u0Var.l().a(u0Var.l().c), u0Var.k().a(u0Var.k().d), u0Var.f() == i.CROSSED);
            case 1:
                return e1.s(new c0(u0Var.l().a(u0Var.l().c), u0Var.k().a(u0Var.k().d), u0Var.f() == i.CROSSED), u0Var);
            case 2:
                return e1.h(u0Var, e0.c);
            case 3:
                return e1.h(u0Var, e0.b);
            default:
                c0 c0VarH = u0Var.h();
                if (c0VarH == null) {
                    return e1.h(u0Var, e0.c);
                }
                b0 b0Var = c0VarH.b;
                b0 b0Var2 = c0VarH.a;
                if (u0Var.b()) {
                    b0VarK2 = e1.k(u0Var, u0Var.l(), b0Var2);
                    b0VarK = b0Var;
                    b0Var = b0Var2;
                    b0Var2 = b0VarK2;
                } else {
                    b0VarK = e1.k(u0Var, u0Var.k(), b0Var);
                    b0VarK2 = b0VarK;
                }
                if (kotlin.jvm.internal.n.d(b0VarK2, b0Var)) {
                    return c0VarH;
                }
                if (u0Var.f() != i.CROSSED && (u0Var.f() != i.COLLAPSED || b0Var2.b <= b0VarK.b)) {
                    z = false;
                }
                return e1.s(new c0(b0Var2, b0VarK, z), u0Var);
        }
    }
}
