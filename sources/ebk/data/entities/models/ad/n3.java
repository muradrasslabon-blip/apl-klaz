package ebk.data.entities.models.ad;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n3 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ n3[] $VALUES;
    public static final n3 CAN_BE_EXTENDED_WITH_AUTO_EXT_FEE = new n3("CAN_BE_EXTENDED_WITH_AUTO_EXT_FEE", 0);
    public static final n3 CAN_BE_EXTENDED_WITH_REALESTATE_EXT_FEE = new n3("CAN_BE_EXTENDED_WITH_REALESTATE_EXT_FEE", 1);
    public static final n3 CAN_BE_EXTENDED = new n3("CAN_BE_EXTENDED", 2);
    public static final n3 CANNOT_BE_EXTENDED = new n3("CANNOT_BE_EXTENDED", 3);
    public static final n3 CANNOT_BE_EXTENDED_UNLIMITED = new n3("CANNOT_BE_EXTENDED_UNLIMITED", 4);
    public static final n3 CANNOT_BE_EXTENDED_PENDING = new n3("CANNOT_BE_EXTENDED_PENDING", 5);
    public static final n3 CAN_BE_EXTENDED_WITH_FEE = new n3("CAN_BE_EXTENDED_WITH_FEE", 6);

    private static final /* synthetic */ n3[] $values() {
        return new n3[]{CAN_BE_EXTENDED_WITH_AUTO_EXT_FEE, CAN_BE_EXTENDED_WITH_REALESTATE_EXT_FEE, CAN_BE_EXTENDED, CANNOT_BE_EXTENDED, CANNOT_BE_EXTENDED_UNLIMITED, CANNOT_BE_EXTENDED_PENDING, CAN_BE_EXTENDED_WITH_FEE};
    }

    static {
        n3[] n3VarArr$values = $values();
        $VALUES = n3VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(n3VarArr$values);
    }

    private n3(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static n3 valueOf(String str) {
        return (n3) Enum.valueOf(n3.class, str);
    }

    public static n3[] values() {
        return (n3[]) $VALUES.clone();
    }
}
