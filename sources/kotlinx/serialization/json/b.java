package kotlinx.serialization.json;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b ARRAY_WRAPPED;
    public static final b AUTO_DETECT;
    public static final b WHITESPACE_SEPARATED;

    static {
        b bVar = new b("WHITESPACE_SEPARATED", 0);
        WHITESPACE_SEPARATED = bVar;
        b bVar2 = new b("ARRAY_WRAPPED", 1);
        ARRAY_WRAPPED = bVar2;
        b bVar3 = new b("AUTO_DETECT", 2);
        AUTO_DETECT = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        $VALUES = bVarArr;
        $ENTRIES = new kotlin.enums.b(bVarArr);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}
