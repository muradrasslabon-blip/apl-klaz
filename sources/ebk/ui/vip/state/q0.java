package ebk.ui.vip.state;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class q0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ q0[] $VALUES;
    public static final q0 LANDSCAPE = new q0("LANDSCAPE", 0);
    public static final q0 PORTRAIT = new q0("PORTRAIT", 1);
    public static final q0 SQUARE = new q0("SQUARE", 2);

    private static final /* synthetic */ q0[] $values() {
        return new q0[]{LANDSCAPE, PORTRAIT, SQUARE};
    }

    static {
        q0[] q0VarArr$values = $values();
        $VALUES = q0VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(q0VarArr$values);
    }

    private q0(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static q0 valueOf(String str) {
        return (q0) Enum.valueOf(q0.class, str);
    }

    public static q0[] values() {
        return (q0[]) $VALUES.clone();
    }
}
