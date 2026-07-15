package androidx.compose.runtime;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class p1 {
    public q1 a;
    public int b;
    public b c;
    public Function2 d;
    public int e;
    public androidx.collection.i0 f;
    public androidx.collection.r0 g;

    public p1(q1 q1Var) {
        this.a = q1Var;
    }

    public final boolean a() {
        if (this.a != null) {
            b bVar = this.c;
            if (bVar != null ? bVar.a() : false) {
                return true;
            }
        }
        return false;
    }

    public final void b() {
        q1 q1Var = this.a;
        if (q1Var != null) {
            q1Var.k(this, null);
        }
    }

    public final r0 c(Object obj) {
        r0 r0VarK;
        q1 q1Var = this.a;
        return (q1Var == null || (r0VarK = q1Var.k(this, obj)) == null) ? r0.IGNORED : r0VarK;
    }

    public final void d() {
        q1 q1Var = this.a;
        if (q1Var != null) {
            q1Var.a();
        }
        this.a = null;
        this.f = null;
        this.g = null;
        this.d = null;
    }

    public final void e(boolean z) {
        int i = this.b;
        this.b = z ? i | 32 : i & (-33);
    }

    public final void f(Function2 function2) {
        this.d = function2;
    }
}
