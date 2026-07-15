package kotlinx.coroutines.sync;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface a {
    Object a(Continuation continuation);

    boolean d();

    void e(Object obj);

    boolean tryLock();
}
