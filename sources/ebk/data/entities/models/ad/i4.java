package ebk.data.entities.models.ad;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i4 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ i4[] $VALUES;
    public static final h4 Companion;
    public static final i4 BANK11 = new i4("BANK11", 0);
    public static final i4 SMAVA = new i4("SMAVA", 1);
    public static final i4 UNKNOWN = new i4("UNKNOWN", 2);

    private static final /* synthetic */ i4[] $values() {
        return new i4[]{BANK11, SMAVA, UNKNOWN};
    }

    static {
        i4[] i4VarArr$values = $values();
        $VALUES = i4VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(i4VarArr$values);
        Companion = new h4();
    }

    private i4(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static i4 valueOf(String str) {
        return (i4) Enum.valueOf(i4.class, str);
    }

    public static i4[] values() {
        return (i4[]) $VALUES.clone();
    }
}
