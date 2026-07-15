package io.reactivex.rxjava3.internal.subscriptions;

import androidx.appcompat.app.s;
import io.reactivex.rxjava3.exceptions.ProtocolViolationException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements org.reactivestreams.a {
    private static final /* synthetic */ c[] $VALUES;
    public static final c CANCELLED;

    static {
        c cVar = new c("CANCELLED", 0);
        CANCELLED = cVar;
        $VALUES = new c[]{cVar};
    }

    public static void a(AtomicReference atomicReference) {
        org.reactivestreams.a aVar;
        org.reactivestreams.a aVar2 = (org.reactivestreams.a) atomicReference.get();
        c cVar = CANCELLED;
        if (aVar2 == cVar || (aVar = (org.reactivestreams.a) atomicReference.getAndSet(cVar)) == cVar || aVar == null) {
            return;
        }
        aVar.cancel();
    }

    public static boolean b(AtomicReference atomicReference, org.reactivestreams.a aVar) {
        Objects.requireNonNull(aVar, "s is null");
        while (!atomicReference.compareAndSet(null, aVar)) {
            if (atomicReference.get() != null) {
                aVar.cancel();
                if (atomicReference.get() == CANCELLED) {
                    return false;
                }
                io.reactivex.rxjava3.plugins.a.g(new ProtocolViolationException("Subscription already set!"));
                return false;
            }
        }
        return true;
    }

    public static boolean c(long j) {
        if (j > 0) {
            return true;
        }
        io.reactivex.rxjava3.plugins.a.g(new IllegalArgumentException(s.o(j, "n > 0 required but it was ")));
        return false;
    }

    public static boolean d(org.reactivestreams.a aVar, org.reactivestreams.a aVar2) {
        if (aVar2 == null) {
            io.reactivex.rxjava3.plugins.a.g(new NullPointerException("next is null"));
            return false;
        }
        if (aVar == null) {
            return true;
        }
        aVar2.cancel();
        io.reactivex.rxjava3.plugins.a.g(new ProtocolViolationException("Subscription already set!"));
        return false;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    @Override // org.reactivestreams.a
    public final void cancel() {
    }

    @Override // org.reactivestreams.a
    public final void request(long j) {
    }
}
