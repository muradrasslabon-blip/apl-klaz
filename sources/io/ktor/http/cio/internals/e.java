package io.ktor.http.cio.internals;

import com.amazon.aps.shared.analytics.APSEvent;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements io.ktor.utils.io.pool.c {
    @Override // io.ktor.utils.io.pool.c
    public final void K0(Object obj) {
        obj.getClass();
    }

    @Override // io.ktor.utils.io.pool.c
    public final Object c0() {
        return new char[APSEvent.EXCEPTION_LOG_SIZE];
    }

    @Override // io.ktor.utils.io.pool.c
    public final void b() {
    }
}
