package com.algolia.client.model.search;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class a4 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ a4[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final z3 Companion;
    public static final a4 PrefixAll;
    public static final a4 PrefixLast;
    public static final a4 PrefixNone;
    private final String value;

    static {
        a4 a4Var = new a4("PrefixLast", 0, "prefixLast");
        PrefixLast = a4Var;
        a4 a4Var2 = new a4("PrefixAll", 1, "prefixAll");
        PrefixAll = a4Var2;
        a4 a4Var3 = new a4("PrefixNone", 2, "prefixNone");
        PrefixNone = a4Var3;
        a4[] a4VarArr = {a4Var, a4Var2, a4Var3};
        $VALUES = a4VarArr;
        $ENTRIES = new kotlin.enums.b(a4VarArr);
        Companion = new z3();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new y3(0));
    }

    public a4(String str, int i, String str2) {
        this.value = str2;
    }

    public static a4 valueOf(String str) {
        return (a4) Enum.valueOf(a4.class, str);
    }

    public static a4[] values() {
        return (a4[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.value;
    }
}
