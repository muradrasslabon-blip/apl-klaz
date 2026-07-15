package kotlin;

import ebk.data.entities.models.search.SavedSearch;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ k[] $VALUES;
    public static final k NONE;
    public static final k PUBLICATION;
    public static final k SYNCHRONIZED;

    static {
        k kVar = new k("SYNCHRONIZED", 0);
        SYNCHRONIZED = kVar;
        k kVar2 = new k("PUBLICATION", 1);
        PUBLICATION = kVar2;
        k kVar3 = new k(SavedSearch.PUSH_TARGET_NONE, 2);
        NONE = kVar3;
        k[] kVarArr = {kVar, kVar2, kVar3};
        $VALUES = kVarArr;
        $ENTRIES = new kotlin.enums.b(kVarArr);
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) $VALUES.clone();
    }
}
