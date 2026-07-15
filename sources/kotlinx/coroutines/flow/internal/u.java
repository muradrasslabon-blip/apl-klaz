package kotlinx.coroutines.flow.internal;

import kotlin.c0;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.channels.y;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class u implements kotlinx.coroutines.flow.i {
    public final y a;

    public u(kotlinx.coroutines.channels.v vVar) {
        this.a = vVar;
    }

    @Override // kotlinx.coroutines.flow.i
    public final Object emit(Object obj, Continuation continuation) {
        Object objN = this.a.n(obj, continuation);
        return objN == kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED ? objN : c0.a;
    }
}
