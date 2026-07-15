package com.algolia.client.model.search;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class t implements r {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ t[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final t All;
    public static final s Companion;
    private final String value = "all";

    static {
        t tVar = new t();
        All = tVar;
        t[] tVarArr = {tVar};
        $VALUES = tVarArr;
        $ENTRIES = new kotlin.enums.b(tVarArr);
        Companion = new s();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new atd.g.g(12));
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.value;
    }
}
