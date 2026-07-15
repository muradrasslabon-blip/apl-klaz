package ebk.ui.common.compose;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k1 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ k1[] $VALUES;
    public static final k1 START = new k1("START", 0);
    public static final k1 END = new k1("END", 1);

    private static final /* synthetic */ k1[] $values() {
        return new k1[]{START, END};
    }

    static {
        k1[] k1VarArr$values = $values();
        $VALUES = k1VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(k1VarArr$values);
    }

    private k1(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static k1 valueOf(String str) {
        return (k1) Enum.valueOf(k1.class, str);
    }

    public static k1[] values() {
        return (k1[]) $VALUES.clone();
    }
}
