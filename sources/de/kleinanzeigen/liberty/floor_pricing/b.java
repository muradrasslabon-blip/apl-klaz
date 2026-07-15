package de.kleinanzeigen.liberty.floor_pricing;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b Benchmark;
    public static final b Optimized;
    public static final b Unmanaged;

    static {
        b bVar = new b("Unmanaged", 0);
        Unmanaged = bVar;
        b bVar2 = new b("Benchmark", 1);
        Benchmark = bVar2;
        b bVar3 = new b("Optimized", 2);
        Optimized = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        $VALUES = bVarArr;
        $ENTRIES = new kotlin.enums.b(bVarArr);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}
