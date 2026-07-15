package kotlinx.coroutines.rx3;

import io.reactivex.rxjava3.core.l;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.f;
import kotlin.d;
import kotlinx.coroutines.f0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends kotlinx.coroutines.a {
    public final io.reactivex.rxjava3.internal.operators.single.a f;

    public c(f fVar, io.reactivex.rxjava3.internal.operators.single.a aVar) {
        super(fVar, false, true);
        this.f = aVar;
    }

    @Override // kotlinx.coroutines.a
    public final void s0(Throwable th, boolean z) {
        try {
            if (this.f.a(th)) {
                return;
            }
        } catch (Throwable th2) {
            d.b(th, th2);
        }
        if (th instanceof CancellationException) {
            return;
        }
        try {
            io.reactivex.rxjava3.plugins.a.g(th);
        } catch (Throwable th3) {
            d.b(th, th3);
            f0.f(this.e, th);
        }
    }

    @Override // kotlinx.coroutines.a
    public final void t0(Object obj) {
        io.reactivex.rxjava3.disposables.b bVar;
        try {
            io.reactivex.rxjava3.internal.operators.single.a aVar = this.f;
            Object obj2 = aVar.get();
            io.reactivex.rxjava3.internal.disposables.b bVar2 = io.reactivex.rxjava3.internal.disposables.b.DISPOSED;
            if (obj2 == bVar2 || (bVar = (io.reactivex.rxjava3.disposables.b) aVar.getAndSet(bVar2)) == bVar2) {
                return;
            }
            l lVar = aVar.a;
            try {
                if (obj == null) {
                    lVar.onError(io.reactivex.rxjava3.internal.util.d.a("onSuccess called with a null value."));
                } else {
                    lVar.onSuccess(obj);
                }
                if (bVar != null) {
                    bVar.b();
                }
            } catch (Throwable th) {
                if (bVar != null) {
                    bVar.b();
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (th2 instanceof CancellationException) {
                return;
            }
            try {
                io.reactivex.rxjava3.plugins.a.g(th2);
            } catch (Throwable th3) {
                d.b(th2, th3);
                f0.f(this.e, th2);
            }
        }
    }
}
