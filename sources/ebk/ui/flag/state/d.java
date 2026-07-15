package ebk.ui.flag.state;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final d REASON = new d("REASON", 0);
    public static final d SUBREASON = new d("SUBREASON", 1);
    public static final d DETAILS = new d("DETAILS", 2);
    public static final d CONTACT = new d("CONTACT", 3);
    public static final d DONE = new d("DONE", 4);

    private static final /* synthetic */ d[] $values() {
        return new d[]{REASON, SUBREASON, DETAILS, CONTACT, DONE};
    }

    static {
        d[] dVarArr$values = $values();
        $VALUES = dVarArr$values;
        $ENTRIES = g0.d(dVarArr$values);
    }

    private d(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }
}
