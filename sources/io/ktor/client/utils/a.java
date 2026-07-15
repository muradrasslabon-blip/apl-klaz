package io.ktor.client.utils;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public static final io.ktor.events.a a = new io.ktor.events.a(0);
    public static final io.ktor.events.a b = new io.ktor.events.a(0);
    public static final io.ktor.events.a c = new io.ktor.events.a(0);
    public static final io.ktor.events.a d = new io.ktor.events.a(0);
    public static final io.ktor.events.a e = new io.ktor.events.a(0);

    public static final Throwable a(Throwable th) {
        th.getClass();
        Throwable cause = th;
        while (true) {
            if (!(cause instanceof CancellationException)) {
                if (cause == null) {
                    break;
                }
                return cause;
            }
            CancellationException cancellationException = (CancellationException) cause;
            if (cause.equals(cancellationException.getCause())) {
                break;
            }
            cause = cancellationException.getCause();
        }
        return th;
    }
}
