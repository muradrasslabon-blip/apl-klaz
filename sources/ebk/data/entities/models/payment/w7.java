package ebk.data.entities.models.payment;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class w7 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ w7[] $VALUES;
    public static final v7 Companion;
    private final String variant;
    public static final w7 UNKNOWN = new w7("UNKNOWN", 0, "");
    public static final w7 PRIMARY = new w7("PRIMARY", 1, "PRIMARY");
    public static final w7 SECONDARY = new w7("SECONDARY", 2, "SECONDARY");
    public static final w7 TERTIARY = new w7("TERTIARY", 3, "TERTIARY");
    public static final w7 GHOST = new w7("GHOST", 4, "GHOST");
    public static final w7 CRITICAL = new w7("CRITICAL", 5, "CRITICAL");

    private static final /* synthetic */ w7[] $values() {
        return new w7[]{UNKNOWN, PRIMARY, SECONDARY, TERTIARY, GHOST, CRITICAL};
    }

    static {
        w7[] w7VarArr$values = $values();
        $VALUES = w7VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(w7VarArr$values);
        Companion = new v7();
    }

    private w7(String str, int i, String str2) {
        this.variant = str2;
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static w7 valueOf(String str) {
        return (w7) Enum.valueOf(w7.class, str);
    }

    public static w7[] values() {
        return (w7[]) $VALUES.clone();
    }

    public final String getVariant() {
        return this.variant;
    }
}
