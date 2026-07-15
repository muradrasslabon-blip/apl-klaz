package ebk.ui.payment;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final c Companion;
    public static final d UNKNOWN = new d("UNKNOWN", 0);
    public static final d SEND_MESSAGE = new d("SEND_MESSAGE", 1);
    public static final d MAKE_OFFER = new d("MAKE_OFFER", 2);

    private static final /* synthetic */ d[] $values() {
        return new d[]{UNKNOWN, SEND_MESSAGE, MAKE_OFFER};
    }

    static {
        d[] dVarArr$values = $values();
        $VALUES = dVarArr$values;
        $ENTRIES = g0.d(dVarArr$values);
        Companion = new c();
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
