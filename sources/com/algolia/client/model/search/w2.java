package com.algolia.client.model.search;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class w2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ w2[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final v2 Companion;
    public static final w2 KeywordSearch;
    public static final w2 NeuralSearch;
    private final String value;

    static {
        w2 w2Var = new w2("NeuralSearch", 0, "neuralSearch");
        NeuralSearch = w2Var;
        w2 w2Var2 = new w2("KeywordSearch", 1, "keywordSearch");
        KeywordSearch = w2Var2;
        w2[] w2VarArr = {w2Var, w2Var2};
        $VALUES = w2VarArr;
        $ENTRIES = new kotlin.enums.b(w2VarArr);
        Companion = new v2();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new atd.g.g(26));
    }

    public w2(String str, int i, String str2) {
        this.value = str2;
    }

    public static w2 valueOf(String str) {
        return (w2) Enum.valueOf(w2.class, str);
    }

    public static w2[] values() {
        return (w2[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.value;
    }
}
