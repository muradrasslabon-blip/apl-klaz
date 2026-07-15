package com.algolia.client.model.search;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class p6 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ p6[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final p6 Alpha;
    public static final o6 Companion;
    public static final p6 Count;
    public static final p6 Hidden;
    private final String value;

    static {
        p6 p6Var = new p6("Count", 0, "count");
        Count = p6Var;
        p6 p6Var2 = new p6("Alpha", 1, "alpha");
        Alpha = p6Var2;
        p6 p6Var3 = new p6("Hidden", 2, "hidden");
        Hidden = p6Var3;
        p6[] p6VarArr = {p6Var, p6Var2, p6Var3};
        $VALUES = p6VarArr;
        $ENTRIES = new kotlin.enums.b(p6VarArr);
        Companion = new o6();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new q5(12));
    }

    public p6(String str, int i, String str2) {
        this.value = str2;
    }

    public static p6 valueOf(String str) {
        return (p6) Enum.valueOf(p6.class, str);
    }

    public static p6[] values() {
        return (p6[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.value;
    }
}
