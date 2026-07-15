package com.algolia.client.model.search;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class d {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final c Companion;
    public static final d IgnoreConjugations;
    public static final d IgnorePlurals;
    public static final d MultiWordsSynonym;
    public static final d SingleWordSynonym;
    private final String value;

    static {
        d dVar = new d("IgnorePlurals", 0, "ignorePlurals");
        IgnorePlurals = dVar;
        d dVar2 = new d("SingleWordSynonym", 1, "singleWordSynonym");
        SingleWordSynonym = dVar2;
        d dVar3 = new d("MultiWordsSynonym", 2, "multiWordsSynonym");
        MultiWordsSynonym = dVar3;
        d dVar4 = new d("IgnoreConjugations", 3, "ignoreConjugations");
        IgnoreConjugations = dVar4;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4};
        $VALUES = dVarArr;
        $ENTRIES = new kotlin.enums.b(dVarArr);
        Companion = new c();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new atd.g.g(10));
    }

    public d(String str, int i, String str2) {
        this.value = str2;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.value;
    }
}
