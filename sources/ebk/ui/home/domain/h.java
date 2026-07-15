package ebk.ui.home.domain;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ h[] $VALUES;
    public static final h RATIO_1_1 = new h("RATIO_1_1", 0);
    public static final h RATIO_2_1 = new h("RATIO_2_1", 1);
    public static final h RATIO_3_2 = new h("RATIO_3_2", 2);
    public static final h RATIO_4_3 = new h("RATIO_4_3", 3);
    public static final h RATIO_3_4 = new h("RATIO_3_4", 4);
    public static final h UNKNOWN = new h("UNKNOWN", 5);

    private static final /* synthetic */ h[] $values() {
        return new h[]{RATIO_1_1, RATIO_2_1, RATIO_3_2, RATIO_4_3, RATIO_3_4, UNKNOWN};
    }

    static {
        h[] hVarArr$values = $values();
        $VALUES = hVarArr$values;
        $ENTRIES = g0.d(hVarArr$values);
    }

    private h(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) $VALUES.clone();
    }
}
