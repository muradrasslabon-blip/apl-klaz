package io.reactivex.rxjava3.internal.disposables;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements io.reactivex.rxjava3.operators.b {
    private static final /* synthetic */ c[] $VALUES;
    public static final c INSTANCE;
    public static final c NEVER;

    static {
        c cVar = new c("INSTANCE", 0);
        INSTANCE = cVar;
        c cVar2 = new c("NEVER", 1);
        NEVER = cVar2;
        $VALUES = new c[]{cVar, cVar2};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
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

    @Override // io.reactivex.rxjava3.disposables.b
    public final void b() {
    }

    @Override // io.reactivex.rxjava3.operators.f
    public final void clear() {
    }
}
