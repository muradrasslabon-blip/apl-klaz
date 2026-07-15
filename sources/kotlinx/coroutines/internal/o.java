package kotlinx.coroutines.internal;

import io.ktor.http.e0;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class o extends kotlinx.coroutines.a implements kotlin.coroutines.jvm.internal.d {
    public final Continuation f;

    public o(Continuation continuation, kotlin.coroutines.f fVar) {
        super(fVar, true, true);
        this.f = continuation;
    }

    @Override // kotlinx.coroutines.u1
    public final boolean Z() {
        return true;
    }

    @Override // kotlin.coroutines.jvm.internal.d
    public final kotlin.coroutines.jvm.internal.d getCallerFrame() {
        Continuation continuation = this.f;
        if (continuation instanceof kotlin.coroutines.jvm.internal.d) {
            return (kotlin.coroutines.jvm.internal.d) continuation;
        }
        return null;
    }

    @Override // kotlinx.coroutines.u1
    public void q(Object obj) {
        b.j(f0.h(obj), e0.f(this.f));
    }

    @Override // kotlinx.coroutines.u1
    public void s(Object obj) {
        this.f.resumeWith(f0.h(obj));
    }

    public void v0() {
    }
}
