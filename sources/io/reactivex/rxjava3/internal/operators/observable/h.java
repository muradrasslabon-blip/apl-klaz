package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends io.reactivex.rxjava3.internal.observers.a {
    public final io.reactivex.rxjava3.functions.c e;

    public h(io.reactivex.rxjava3.core.g gVar, io.reactivex.rxjava3.functions.c cVar) {
        super(gVar);
        this.e = cVar;
    }

    @Override // io.reactivex.rxjava3.core.g
    public final void onNext(Object obj) {
        try {
            if (this.e.test(obj)) {
                this.a.onNext(obj);
            }
        } catch (Throwable th) {
            io.reactivex.rxjava3.exceptions.c.K(th);
            this.b.b();
            onError(th);
        }
    }

    @Override // io.reactivex.rxjava3.operators.f
    public final Object poll() {
        Object objPoll;
        do {
            objPoll = this.c.poll();
            if (objPoll == null) {
                break;
            }
        } while (!this.e.test(objPoll));
        return objPoll;
    }
}
