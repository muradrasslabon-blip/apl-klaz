package ebk.ui.custom_views.datepicker2;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a YEAR_MONTH_DAY = new a("YEAR_MONTH_DAY", 0);
    public static final a YEAR_MONTH = new a("YEAR_MONTH", 1);
    public static final a YEAR = new a("YEAR", 2);

    private static final /* synthetic */ a[] $values() {
        return new a[]{YEAR_MONTH_DAY, YEAR_MONTH, YEAR};
    }

    static {
        a[] aVarArr$values = $values();
        $VALUES = aVarArr$values;
        $ENTRIES = g0.d(aVarArr$values);
    }

    private a(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }
}
