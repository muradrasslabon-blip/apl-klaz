package io.reactivex.rxjava3.internal.disposables;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends AtomicReference implements io.reactivex.rxjava3.disposables.b {
    public final /* synthetic */ int a = 1;

    public /* synthetic */ a() {
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void b() {
        kotlinx.coroutines.rx3.b bVar;
        switch (this.a) {
            case 0:
                if (get() != null && (bVar = (kotlinx.coroutines.rx3.b) getAndSet(null)) != null) {
                    try {
                        bVar.a.g(null);
                    } catch (Throwable th) {
                        io.reactivex.rxjava3.exceptions.c.K(th);
                        io.reactivex.rxjava3.plugins.a.g(th);
                        return;
                    }
                    break;
                }
                break;
            default:
                b.a(this);
                break;
        }
    }

    public /* synthetic */ a(Object obj) {
        super(obj);
    }
}
