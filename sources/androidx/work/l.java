package androidx.work;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ l[] $VALUES;
    public static final l APPEND;
    public static final l APPEND_OR_REPLACE;
    public static final l KEEP;
    public static final l REPLACE;

    static {
        l lVar = new l("REPLACE", 0);
        REPLACE = lVar;
        l lVar2 = new l("KEEP", 1);
        KEEP = lVar2;
        l lVar3 = new l("APPEND", 2);
        APPEND = lVar3;
        l lVar4 = new l("APPEND_OR_REPLACE", 3);
        APPEND_OR_REPLACE = lVar4;
        l[] lVarArr = {lVar, lVar2, lVar3, lVar4};
        $VALUES = lVarArr;
        $ENTRIES = new kotlin.enums.b(lVarArr);
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) $VALUES.clone();
    }
}
