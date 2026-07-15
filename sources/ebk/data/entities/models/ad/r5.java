package ebk.data.entities.models.ad;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r5 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ r5[] $VALUES;
    public static final r5 LIST = new r5("LIST", 0);
    public static final r5 GRID = new r5("GRID", 1);
    public static final r5 WIDE = new r5("WIDE", 2);

    private static final /* synthetic */ r5[] $values() {
        return new r5[]{LIST, GRID, WIDE};
    }

    static {
        r5[] r5VarArr$values = $values();
        $VALUES = r5VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(r5VarArr$values);
    }

    private r5(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static r5 valueOf(String str) {
        return (r5) Enum.valueOf(r5.class, str);
    }

    public static r5[] values() {
        return (r5[]) $VALUES.clone();
    }
}
