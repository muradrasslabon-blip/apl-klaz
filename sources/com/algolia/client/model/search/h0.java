package com.algolia.client.model.search;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class h0 implements h2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ h0[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final g0 Companion;
    public static final h0 False;
    public static final h0 True;
    private final String value;

    static {
        h0 h0Var = new h0("True", 0, "true");
        True = h0Var;
        h0 h0Var2 = new h0("False", 1, "false");
        False = h0Var2;
        h0[] h0VarArr = {h0Var, h0Var2};
        $VALUES = h0VarArr;
        $ENTRIES = new kotlin.enums.b(h0VarArr);
        Companion = new g0();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new atd.g.g(14));
    }

    public h0(String str, int i, String str2) {
        this.value = str2;
    }

    public static h0 valueOf(String str) {
        return (h0) Enum.valueOf(h0.class, str);
    }

    public static h0[] values() {
        return (h0[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.value;
    }
}
