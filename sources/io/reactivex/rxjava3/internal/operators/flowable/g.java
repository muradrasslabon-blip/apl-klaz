package io.reactivex.rxjava3.internal.operators.flowable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements io.reactivex.rxjava3.functions.a {
    private static final /* synthetic */ g[] $VALUES;
    public static final g INSTANCE;

    static {
        g gVar = new g("INSTANCE", 0);
        INSTANCE = gVar;
        $VALUES = new g[]{gVar};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }

    @Override // io.reactivex.rxjava3.functions.a
    public final void accept(Object obj) {
        ((org.reactivestreams.a) obj).request(Long.MAX_VALUE);
    }
}
