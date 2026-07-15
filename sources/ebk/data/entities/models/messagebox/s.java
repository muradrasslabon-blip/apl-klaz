package ebk.data.entities.models.messagebox;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ s[] $VALUES;
    public static final s SENT = new s("SENT", 0);
    public static final s SENDING = new s("SENDING", 1);
    public static final s FAILED = new s("FAILED", 2);
    public static final s DELIVERED = new s("DELIVERED", 3);

    private static final /* synthetic */ s[] $values() {
        return new s[]{SENT, SENDING, FAILED, DELIVERED};
    }

    static {
        s[] sVarArr$values = $values();
        $VALUES = sVarArr$values;
        $ENTRIES = io.ktor.http.g0.d(sVarArr$values);
    }

    private s(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) $VALUES.clone();
    }
}
