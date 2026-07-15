package ebk.data.entities.models.ad;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ s0[] $VALUES;
    public static final r0 Companion;
    public static final s0 ACTIVE = new s0("ACTIVE", 0);
    public static final s0 PAUSED = new s0("PAUSED", 1);
    public static final s0 DELETED = new s0("DELETED", 2);
    public static final s0 DELAYED = new s0("DELAYED", 3);
    public static final s0 PENDING = new s0("PENDING", 4);
    public static final s0 STALLED = new s0("STALLED", 5);

    private static final /* synthetic */ s0[] $values() {
        return new s0[]{ACTIVE, PAUSED, DELETED, DELAYED, PENDING, STALLED};
    }

    static {
        s0[] s0VarArr$values = $values();
        $VALUES = s0VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(s0VarArr$values);
        Companion = new r0();
    }

    private s0(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static s0 valueOf(String str) {
        return (s0) Enum.valueOf(s0.class, str);
    }

    public static s0[] values() {
        return (s0[]) $VALUES.clone();
    }
}
