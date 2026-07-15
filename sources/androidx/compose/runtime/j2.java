package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j2 extends androidx.compose.runtime.snapshots.b0 implements androidx.compose.runtime.snapshots.o, y2, b1 {
    public i2 b;

    @Override // androidx.compose.runtime.snapshots.a0
    public final void b(androidx.compose.runtime.snapshots.c0 c0Var) {
        c0Var.getClass();
        this.b = (i2) c0Var;
    }

    @Override // androidx.compose.runtime.snapshots.a0
    public final androidx.compose.runtime.snapshots.c0 c() {
        return this.b;
    }

    @Override // androidx.compose.runtime.snapshots.o
    public final p2 e() {
        return g.g;
    }

    @Override // androidx.compose.runtime.y2
    public final Object getValue() {
        return Float.valueOf(j());
    }

    @Override // androidx.compose.runtime.snapshots.a0
    public final androidx.compose.runtime.snapshots.c0 h(androidx.compose.runtime.snapshots.c0 c0Var, androidx.compose.runtime.snapshots.c0 c0Var2, androidx.compose.runtime.snapshots.c0 c0Var3) {
        if (((i2) c0Var2).c == ((i2) c0Var3).c) {
            return c0Var2;
        }
        return null;
    }

    public final float j() {
        return ((i2) androidx.compose.runtime.snapshots.m.t(this.b, this)).c;
    }

    public final void k(float f) {
        androidx.compose.runtime.snapshots.f fVarJ;
        i2 i2Var = (i2) androidx.compose.runtime.snapshots.m.h(this.b);
        if (i2Var.c == f) {
            return;
        }
        i2 i2Var2 = this.b;
        synchronized (androidx.compose.runtime.snapshots.m.c) {
            fVarJ = androidx.compose.runtime.snapshots.m.j();
            ((i2) androidx.compose.runtime.snapshots.m.o(i2Var2, this, fVarJ, i2Var)).c = f;
        }
        androidx.compose.runtime.snapshots.m.n(fVarJ, this);
    }

    @Override // androidx.compose.runtime.b1
    public final void setValue(Object obj) {
        k(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((i2) androidx.compose.runtime.snapshots.m.h(this.b)).c + ")@" + hashCode();
    }
}
