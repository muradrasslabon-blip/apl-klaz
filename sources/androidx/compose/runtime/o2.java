package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o2 extends androidx.compose.runtime.snapshots.b0 implements androidx.compose.runtime.snapshots.o {
    public final p2 b;
    public n2 c;

    public o2(Object obj, p2 p2Var) {
        this.b = p2Var;
        androidx.compose.runtime.snapshots.f fVarJ = androidx.compose.runtime.snapshots.m.j();
        n2 n2Var = new n2(fVarJ.g(), obj);
        if (!(fVarJ instanceof androidx.compose.runtime.snapshots.a)) {
            n2Var.b = new n2(1L, obj);
        }
        this.c = n2Var;
    }

    @Override // androidx.compose.runtime.snapshots.a0
    public final void b(androidx.compose.runtime.snapshots.c0 c0Var) {
        c0Var.getClass();
        this.c = (n2) c0Var;
    }

    @Override // androidx.compose.runtime.snapshots.a0
    public final androidx.compose.runtime.snapshots.c0 c() {
        return this.c;
    }

    @Override // androidx.compose.runtime.snapshots.o
    public final p2 e() {
        return this.b;
    }

    @Override // androidx.compose.runtime.y2
    public final Object getValue() {
        return ((n2) androidx.compose.runtime.snapshots.m.t(this.c, this)).c;
    }

    @Override // androidx.compose.runtime.snapshots.a0
    public final androidx.compose.runtime.snapshots.c0 h(androidx.compose.runtime.snapshots.c0 c0Var, androidx.compose.runtime.snapshots.c0 c0Var2, androidx.compose.runtime.snapshots.c0 c0Var3) {
        if (this.b.b(((n2) c0Var2).c, ((n2) c0Var3).c)) {
            return c0Var2;
        }
        return null;
    }

    @Override // androidx.compose.runtime.b1
    public final void setValue(Object obj) {
        androidx.compose.runtime.snapshots.f fVarJ;
        n2 n2Var = (n2) androidx.compose.runtime.snapshots.m.h(this.c);
        if (this.b.b(n2Var.c, obj)) {
            return;
        }
        n2 n2Var2 = this.c;
        synchronized (androidx.compose.runtime.snapshots.m.c) {
            fVarJ = androidx.compose.runtime.snapshots.m.j();
            ((n2) androidx.compose.runtime.snapshots.m.o(n2Var2, this, fVarJ, n2Var)).c = obj;
        }
        androidx.compose.runtime.snapshots.m.n(fVarJ, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((n2) androidx.compose.runtime.snapshots.m.h(this.c)).c + ")@" + hashCode();
    }
}
