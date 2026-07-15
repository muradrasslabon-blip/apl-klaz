package kotlinx.serialization.json;

import ebk.data.entities.models.search.SavedSearch;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a ALL_JSON_OBJECTS;
    public static final a NONE;
    public static final a POLYMORPHIC;

    static {
        a aVar = new a(SavedSearch.PUSH_TARGET_NONE, 0);
        NONE = aVar;
        a aVar2 = new a("ALL_JSON_OBJECTS", 1);
        ALL_JSON_OBJECTS = aVar2;
        a aVar3 = new a("POLYMORPHIC", 2);
        POLYMORPHIC = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        $VALUES = aVarArr;
        $ENTRIES = new kotlin.enums.b(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }
}
