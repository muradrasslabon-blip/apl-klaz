package io.reactivex.rxjava3.internal.operators.observable;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends io.reactivex.rxjava3.internal.observers.a {
    public Object e;
    public boolean f;

    @Override // io.reactivex.rxjava3.internal.observers.a, io.reactivex.rxjava3.operators.c
    public final int d() {
        return 0;
    }

    @Override // io.reactivex.rxjava3.core.g
    public final void onNext(Object obj) {
        if (this.d) {
            return;
        }
        try {
            if (this.f) {
                boolean zEquals = Objects.equals(this.e, obj);
                this.e = obj;
                if (zEquals) {
                    return;
                }
            } else {
                this.f = true;
                this.e = obj;
            }
            this.a.onNext(obj);
        } catch (Throwable th) {
            io.reactivex.rxjava3.exceptions.c.K(th);
            this.b.b();
            onError(th);
        }
    }

    @Override // io.reactivex.rxjava3.operators.f
    public final Object poll() {
        while (true) {
            Object objPoll = this.c.poll();
            if (objPoll == null) {
                return null;
            }
            if (!this.f) {
                this.f = true;
                this.e = objPoll;
                return objPoll;
            }
            if (!Objects.equals(this.e, objPoll)) {
                this.e = objPoll;
                return objPoll;
            }
            this.e = objPoll;
        }
    }
}
