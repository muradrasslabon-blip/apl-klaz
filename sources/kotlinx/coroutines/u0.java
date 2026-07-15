package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class u0 extends w {
    public static final /* synthetic */ int e = 0;
    public long b;
    public boolean c;
    public kotlin.collections.m d;

    @Override // kotlinx.coroutines.w
    public final w Y(int i) {
        kotlinx.coroutines.internal.b.c(i);
        return this;
    }

    public final void Z(boolean z) {
        long j = this.b - (z ? 4294967296L : 1L);
        this.b = j;
        if (j <= 0 && this.c) {
            shutdown();
        }
    }

    public final void b0(n0 n0Var) {
        kotlin.collections.m mVar = this.d;
        if (mVar == null) {
            mVar = new kotlin.collections.m();
            this.d = mVar;
        }
        mVar.addLast(n0Var);
    }

    public final void g0(boolean z) {
        this.b = (z ? 4294967296L : 1L) + this.b;
        if (z) {
            return;
        }
        this.c = true;
    }

    public abstract long j0();

    public final boolean l0() {
        kotlin.collections.m mVar = this.d;
        if (mVar == null) {
            return false;
        }
        n0 n0Var = (n0) (mVar.isEmpty() ? null : mVar.removeFirst());
        if (n0Var == null) {
            return false;
        }
        n0Var.run();
        return true;
    }

    public abstract void shutdown();
}
