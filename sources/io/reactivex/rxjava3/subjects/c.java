package io.reactivex.rxjava3.subjects;

import io.reactivex.rxjava3.core.g;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends AtomicBoolean implements io.reactivex.rxjava3.disposables.b {
    public final g a;
    public final d b;

    public c(g gVar, d dVar) {
        this.a = gVar;
        this.b = dVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void b() {
        if (compareAndSet(false, true)) {
            this.b.e(this);
        }
    }
}
