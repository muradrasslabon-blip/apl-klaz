package io.ktor.utils.io;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface e extends g {
    default void a(Throwable th) {
        Object nVar;
        Continuation continuationC = c();
        if (th != null) {
            nVar = new kotlin.n(th);
        } else {
            g.a.getClass();
            nVar = kotlin.c0.a;
        }
        continuationC.resumeWith(nVar);
    }

    default void b() {
        Continuation continuationC = c();
        g.a.getClass();
        continuationC.resumeWith(kotlin.c0.a);
    }

    Continuation c();

    Throwable getCreated();
}
