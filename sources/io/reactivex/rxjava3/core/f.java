package io.reactivex.rxjava3.core;

import io.reactivex.rxjava3.internal.operators.flowable.n;
import io.reactivex.rxjava3.internal.operators.flowable.q;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f {
    public final void a(g gVar) {
        try {
            b(gVar);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            io.reactivex.rxjava3.exceptions.c.K(th);
            io.reactivex.rxjava3.plugins.a.g(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void b(g gVar);

    public final b d(a aVar) {
        Objects.requireNonNull(aVar, "strategy is null");
        int i = 1;
        io.reactivex.rxjava3.internal.operators.flowable.b bVar = new io.reactivex.rxjava3.internal.operators.flowable.b(this, i);
        int i2 = e.a[aVar.ordinal()];
        if (i2 == 1) {
            return new io.reactivex.rxjava3.internal.operators.flowable.e(bVar);
        }
        if (i2 == 2) {
            return new q(bVar, i);
        }
        if (i2 == 3) {
            return bVar;
        }
        if (i2 == 4) {
            return new q(bVar, 0);
        }
        int i3 = b.a;
        io.reactivex.rxjava3.internal.functions.b.a(i3, "capacity");
        return new n(bVar, i3);
    }
}
