package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.l;
import kotlinx.coroutines.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c extends a {
    private final kotlin.coroutines.f _context;
    private transient Continuation<Object> intercepted;

    public c(Continuation continuation) {
        this(continuation, continuation != null ? continuation.getContext() : null);
    }

    @Override // kotlin.coroutines.Continuation
    public kotlin.coroutines.f getContext() {
        kotlin.coroutines.f fVar = this._context;
        fVar.getClass();
        return fVar;
    }

    public final Continuation<Object> intercepted() {
        Continuation<Object> continuation = this.intercepted;
        if (continuation != null) {
            return continuation;
        }
        w wVar = (w) getContext().get(kotlin.coroutines.c.a);
        Continuation<Object> eVar = wVar != null ? new kotlinx.coroutines.internal.e(wVar, this) : this;
        this.intercepted = eVar;
        return eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public void releaseIntercepted() {
        Continuation<Object> continuation = this.intercepted;
        if (continuation != null && continuation != this) {
            kotlin.coroutines.d dVar = getContext().get(kotlin.coroutines.c.a);
            dVar.getClass();
            kotlinx.coroutines.internal.e eVar = (kotlinx.coroutines.internal.e) continuation;
            eVar.j();
            l lVarM = eVar.m();
            if (lVarM != null) {
                lVarM.n();
            }
        }
        this.intercepted = b.a;
    }

    public c(Continuation continuation, kotlin.coroutines.f fVar) {
        super(continuation);
        this._context = fVar;
    }
}
