package com.algolia.client.model.search;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class g7 implements e7 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ g7[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final f7 Companion;
    public static final g7 False;
    public static final g7 Min;
    public static final g7 Strict;
    public static final g7 True;
    private final String value;

    static {
        g7 g7Var = new g7("Min", 0, "min");
        Min = g7Var;
        g7 g7Var2 = new g7("Strict", 1, "strict");
        Strict = g7Var2;
        g7 g7Var3 = new g7("True", 2, "true");
        True = g7Var3;
        g7 g7Var4 = new g7("False", 3, "false");
        False = g7Var4;
        g7[] g7VarArr = {g7Var, g7Var2, g7Var3, g7Var4};
        $VALUES = g7VarArr;
        $ENTRIES = new kotlin.enums.b(g7VarArr);
        Companion = new f7();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new q5(15));
    }

    public g7(String str, int i, String str2) {
        this.value = str2;
    }

    public static g7 valueOf(String str) {
        return (g7) Enum.valueOf(g7.class, str);
    }

    public static g7[] values() {
        return (g7[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.value;
    }
}
