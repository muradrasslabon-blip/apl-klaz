package de.kleinanzeigen.liberty.bing;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class s {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ s[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final s CATEGORY_NAME;
    public static final s CQT;
    public static final r Companion;
    public static final s KEYWORD;
    public static final s LSK;
    private final String value;

    static {
        s sVar = new s("LSK", 0, "lsk");
        LSK = sVar;
        s sVar2 = new s("KEYWORD", 1, "keyword");
        KEYWORD = sVar2;
        s sVar3 = new s("CQT", 2, "cqt");
        CQT = sVar3;
        s sVar4 = new s("CATEGORY_NAME", 3, "categoryName");
        CATEGORY_NAME = sVar4;
        s[] sVarArr = {sVar, sVar2, sVar3, sVar4};
        $VALUES = sVarArr;
        $ENTRIES = new kotlin.enums.b(sVarArr);
        Companion = new r();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new com.uid2.prebid.a(20));
    }

    public s(String str, int i, String str2) {
        this.value = str2;
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) $VALUES.clone();
    }
}
