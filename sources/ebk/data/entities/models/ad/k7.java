package ebk.data.entities.models.ad;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k7 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ k7[] $VALUES;
    public static final k7 PRIVATE = new k7("PRIVATE", 0);
    public static final k7 COMMERCIAL = new k7("COMMERCIAL", 1);

    private static final /* synthetic */ k7[] $values() {
        return new k7[]{PRIVATE, COMMERCIAL};
    }

    static {
        k7[] k7VarArr$values = $values();
        $VALUES = k7VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(k7VarArr$values);
    }

    private k7(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static k7 valueOf(String str) {
        return (k7) Enum.valueOf(k7.class, str);
    }

    public static k7[] values() {
        return (k7[]) $VALUES.clone();
    }
}
