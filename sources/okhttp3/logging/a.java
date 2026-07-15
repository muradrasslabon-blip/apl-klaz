package okhttp3.logging;

import ebk.data.entities.models.search.SavedSearch;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a BASIC;
    public static final a BODY;
    public static final a HEADERS;
    public static final a NONE;

    static {
        a aVar = new a(SavedSearch.PUSH_TARGET_NONE, 0);
        NONE = aVar;
        a aVar2 = new a("BASIC", 1);
        BASIC = aVar2;
        a aVar3 = new a("HEADERS", 2);
        HEADERS = aVar3;
        a aVar4 = new a("BODY", 3);
        BODY = aVar4;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4};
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
