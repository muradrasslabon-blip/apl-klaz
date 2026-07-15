package ebk.data.entities.models.ad;

import ebk.data.entities.models.search.SavedSearch;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class w1 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ w1[] $VALUES;
    public static final v1 Companion;
    public static final w1 MOBILE_DE = new w1("MOBILE_DE", 0);
    public static final w1 REAL_ESTATE = new w1("REAL_ESTATE", 1);
    public static final w1 NONE = new w1(SavedSearch.PUSH_TARGET_NONE, 2);

    private static final /* synthetic */ w1[] $values() {
        return new w1[]{MOBILE_DE, REAL_ESTATE, NONE};
    }

    static {
        w1[] w1VarArr$values = $values();
        $VALUES = w1VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(w1VarArr$values);
        Companion = new v1();
    }

    private w1(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static w1 valueOf(String str) {
        return (w1) Enum.valueOf(w1.class, str);
    }

    public static w1[] values() {
        return (w1[]) $VALUES.clone();
    }
}
