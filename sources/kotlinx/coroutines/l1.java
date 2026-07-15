package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class l1 extends kotlinx.coroutines.internal.h implements r0, e1 {
    public u1 g;

    @Override // kotlinx.coroutines.r0
    public final void b() {
        q().k0(this);
    }

    @Override // kotlinx.coroutines.e1
    public final x1 c() {
        return null;
    }

    @Override // kotlinx.coroutines.e1
    public final boolean d() {
        return true;
    }

    public j1 getParent() {
        return q();
    }

    public final u1 q() {
        u1 u1Var = this.g;
        if (u1Var != null) {
            return u1Var;
        }
        kotlin.jvm.internal.n.i("job");
        throw null;
    }

    public abstract boolean r();

    public abstract void s(Throwable th);

    @Override // kotlinx.coroutines.internal.h
    public final String toString() {
        return getClass().getSimpleName() + '@' + f0.d(this) + "[job@" + f0.d(q()) + ']';
    }
}
