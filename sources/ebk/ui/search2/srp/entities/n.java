package ebk.ui.search2.srp.entities;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ n[] $VALUES;
    public static final n LIST_VIEW = new n("LIST_VIEW", 0);
    public static final n GRID_VIEW = new n("GRID_VIEW", 1);
    public static final n WIDE_VIEW = new n("WIDE_VIEW", 2);
    public static final n DEFAULT = new n("DEFAULT", 3);

    private static final /* synthetic */ n[] $values() {
        return new n[]{LIST_VIEW, GRID_VIEW, WIDE_VIEW, DEFAULT};
    }

    static {
        n[] nVarArr$values = $values();
        $VALUES = nVarArr$values;
        $ENTRIES = io.ktor.http.g0.d(nVarArr$values);
    }

    private n(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) $VALUES.clone();
    }
}
