package io.reactivex.rxjava3.internal.operators.flowable;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends io.reactivex.rxjava3.internal.subscribers.a {
    public final io.reactivex.rxjava3.functions.b e;

    public h(io.reactivex.rxjava3.core.c cVar, io.reactivex.rxjava3.functions.b bVar) {
        super(cVar);
        this.e = bVar;
    }

    @Override // io.reactivex.rxjava3.core.c
    public final void onNext(Object obj) {
        if (this.d) {
            return;
        }
        try {
            Object objApply = this.e.apply(obj);
            Objects.requireNonNull(objApply, "The mapper function returned a null value.");
            this.a.onNext(objApply);
        } catch (Throwable th) {
            io.reactivex.rxjava3.exceptions.c.K(th);
            this.b.cancel();
            onError(th);
        }
    }

    @Override // io.reactivex.rxjava3.operators.f
    public final Object poll() {
        Object objPoll = this.c.poll();
        if (objPoll == null) {
            return null;
        }
        Object objApply = this.e.apply(objPoll);
        Objects.requireNonNull(objApply, "The mapper function returned a null value.");
        return objApply;
    }
}
