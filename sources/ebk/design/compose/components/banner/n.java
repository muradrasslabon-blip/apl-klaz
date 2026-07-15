package ebk.design.compose.components.banner;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ n[] $VALUES;
    public static final n Info = new n("Info", 0);
    public static final n Announcement = new n("Announcement", 1);
    public static final n Urgent = new n("Urgent", 2);
    public static final n Error = new n("Error", 3);
    public static final n Neutral = new n("Neutral", 4);
    public static final n NeutralWhite = new n("NeutralWhite", 5);

    private static final /* synthetic */ n[] $values() {
        return new n[]{Info, Announcement, Urgent, Error, Neutral, NeutralWhite};
    }

    static {
        n[] nVarArr$values = $values();
        $VALUES = nVarArr$values;
        $ENTRIES = g0.d(nVarArr$values);
    }

    private n(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) $VALUES.clone();
    }
}
