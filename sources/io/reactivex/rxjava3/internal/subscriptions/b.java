package io.reactivex.rxjava3.internal.subscriptions;

import io.reactivex.rxjava3.operators.d;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements d {
    private static final /* synthetic */ b[] $VALUES;
    public static final b INSTANCE;

    static {
        b bVar = new b("INSTANCE", 0);
        INSTANCE = bVar;
        $VALUES = new b[]{bVar};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    @Override // io.reactivex.rxjava3.operators.c
    public final int d() {
        return 2;
    }

    @Override // io.reactivex.rxjava3.operators.f
    public final boolean isEmpty() {
        return true;
    }

    @Override // io.reactivex.rxjava3.operators.f
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.rxjava3.operators.f
    public final Object poll() {
        return null;
    }

    @Override // org.reactivestreams.a
    public final void request(long j) {
        c.c(j);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "EmptySubscription";
    }

    @Override // org.reactivestreams.a
    public final void cancel() {
    }

    @Override // io.reactivex.rxjava3.operators.f
    public final void clear() {
    }
}
