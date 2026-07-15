package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface j1 extends kotlin.coroutines.d {
    r0 D(Function1 function1);

    Object K(Continuation continuation);

    kotlinx.coroutines.selects.c Q();

    boolean d();

    kotlin.sequences.h e();

    void g(CancellationException cancellationException);

    boolean isCancelled();

    r0 p(boolean z, boolean z2, Function1 function1);

    CancellationException r();

    boolean start();

    o v(u1 u1Var);
}
