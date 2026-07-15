package ebk.data.entities.models.ad;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class u0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ u0[] $VALUES;
    public static final t0 Companion;
    public static final u0 OFFERED = new u0("OFFERED", 0);
    public static final u0 WANTED = new u0("WANTED", 1);

    private static final /* synthetic */ u0[] $values() {
        return new u0[]{OFFERED, WANTED};
    }

    static {
        u0[] u0VarArr$values = $values();
        $VALUES = u0VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(u0VarArr$values);
        Companion = new t0();
    }

    private u0(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static u0 valueOf(String str) {
        return (u0) Enum.valueOf(u0.class, str);
    }

    public static u0[] values() {
        return (u0[]) $VALUES.clone();
    }
}
