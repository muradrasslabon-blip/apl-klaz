package ebk.data.entities.models.payment;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class v5 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ v5[] $VALUES;
    public static final v5 ADYEN = new v5("ADYEN", 0);
    public static final v5 OPP = new v5("OPP", 1);

    private static final /* synthetic */ v5[] $values() {
        return new v5[]{ADYEN, OPP};
    }

    static {
        v5[] v5VarArr$values = $values();
        $VALUES = v5VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(v5VarArr$values);
    }

    private v5(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static v5 valueOf(String str) {
        return (v5) Enum.valueOf(v5.class, str);
    }

    public static v5[] values() {
        return (v5[]) $VALUES.clone();
    }
}
