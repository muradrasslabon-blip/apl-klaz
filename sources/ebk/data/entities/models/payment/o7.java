package ebk.data.entities.models.payment;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g(with = q6.class)
public final class o7 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ o7[] $VALUES;
    public static final n7 Companion;
    public static final o7 FULL_PROMOTION = new o7("FULL_PROMOTION", 0);
    public static final o7 INTEGRATED = new o7("INTEGRATED", 1);
    public static final o7 MANUAL = new o7("MANUAL", 2);

    private static final /* synthetic */ o7[] $values() {
        return new o7[]{FULL_PROMOTION, INTEGRATED, MANUAL};
    }

    static {
        o7[] o7VarArr$values = $values();
        $VALUES = o7VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(o7VarArr$values);
        Companion = new n7();
    }

    private o7(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static o7 valueOf(String str) {
        return (o7) Enum.valueOf(o7.class, str);
    }

    public static o7[] values() {
        return (o7[]) $VALUES.clone();
    }
}
