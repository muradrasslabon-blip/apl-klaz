package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g extends a {
    public g(Continuation continuation) {
        super(continuation);
        if (continuation == null || continuation.getContext() == kotlin.coroutines.g.a) {
            return;
        }
        com.google.gson.internal.b.n("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // kotlin.coroutines.Continuation
    public final kotlin.coroutines.f getContext() {
        return kotlin.coroutines.g.a;
    }
}
