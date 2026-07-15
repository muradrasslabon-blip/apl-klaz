package kotlinx.coroutines;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends u1 implements i0 {
    public q() {
        super(true);
        W(null);
    }

    @Override // kotlinx.coroutines.i0
    public final com.google.firebase.remoteconfig.internal.rollouts.b J() {
        r1 r1Var = r1.a;
        kotlin.jvm.internal.n0.c(3, r1Var);
        s1 s1Var = s1.a;
        kotlin.jvm.internal.n0.c(3, s1Var);
        return new com.google.firebase.remoteconfig.internal.rollouts.b(this, r1Var, s1Var, null, 25);
    }

    public final boolean s0(Throwable th) {
        return a0(new s(th, false));
    }

    @Override // kotlinx.coroutines.i0
    public final Object w(Continuation continuation) {
        return t(continuation);
    }
}
