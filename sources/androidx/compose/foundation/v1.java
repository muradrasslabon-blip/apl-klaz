package androidx.compose.foundation;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class v1 {
    public final AtomicReference a = new AtomicReference(null);
    public final kotlinx.coroutines.sync.c b = kotlinx.coroutines.sync.d.a();

    public static final void a(v1 v1Var, t1 t1Var) {
        AtomicReference atomicReference = v1Var.a;
        while (true) {
            t1 t1Var2 = (t1) atomicReference.get();
            if (t1Var2 != null && t1Var.a.compareTo(t1Var2.a) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            while (!atomicReference.compareAndSet(t1Var2, t1Var)) {
                if (atomicReference.get() != t1Var2) {
                    break;
                }
            }
            if (t1Var2 != null) {
                t1Var2.b.g(new MutationInterruptedException("Mutation interrupted"));
                return;
            }
            return;
        }
    }

    public static Object b(v1 v1Var, Function1 function1, kotlin.coroutines.jvm.internal.i iVar) {
        s1 s1Var = s1.Default;
        v1Var.getClass();
        return kotlinx.coroutines.b0.l(new androidx.camera.camera2.impl.j2(s1Var, v1Var, function1, (Continuation) null, 3), iVar);
    }
}
