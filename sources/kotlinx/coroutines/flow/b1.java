package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface b1 extends e1, i {
    boolean b(Object obj);

    @Override // kotlinx.coroutines.flow.i
    Object emit(Object obj, Continuation continuation);

    void j();
}
