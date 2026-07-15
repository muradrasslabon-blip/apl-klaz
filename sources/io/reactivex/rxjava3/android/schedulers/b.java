package io.reactivex.rxjava3.android.schedulers;

import io.reactivex.rxjava3.core.j;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    public static final j a;

    static {
        try {
            e eVar = a.a;
            if (eVar == null) {
                throw new NullPointerException("Scheduler Callable returned null");
            }
            a = eVar;
        } catch (Throwable th) {
            throw io.reactivex.rxjava3.internal.util.d.b(th);
        }
    }
}
