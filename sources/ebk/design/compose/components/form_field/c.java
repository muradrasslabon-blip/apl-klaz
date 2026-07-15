package ebk.design.compose.components.form_field;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final c NORMAL = new c("NORMAL", 0);
    public static final c SUCCESS = new c("SUCCESS", 1);
    public static final c ERROR = new c("ERROR", 2);
    public static final c ALERT = new c("ALERT", 3);

    private static final /* synthetic */ c[] $values() {
        return new c[]{NORMAL, SUCCESS, ERROR, ALERT};
    }

    static {
        c[] cVarArr$values = $values();
        $VALUES = cVarArr$values;
        $ENTRIES = g0.d(cVarArr$values);
    }

    private c(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }
}
