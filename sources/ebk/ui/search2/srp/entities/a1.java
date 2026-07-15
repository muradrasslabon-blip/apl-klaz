package ebk.ui.search2.srp.entities;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class a1 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ a1[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final z0 Companion;
    public static final a1 DATE_DESCENDING = new a1("DATE_DESCENDING", 0);
    public static final a1 PRICE_ASCENDING = new a1("PRICE_ASCENDING", 1);
    public static final a1 PRICE_DESCENDING = new a1("PRICE_DESCENDING", 2);
    public static final a1 DISTANCE_ASCENDING = new a1("DISTANCE_ASCENDING", 3);
    public static final a1 RECOMMENDED = new a1("RECOMMENDED", 4);

    private static final /* synthetic */ a1[] $values() {
        return new a1[]{DATE_DESCENDING, PRICE_ASCENDING, PRICE_DESCENDING, DISTANCE_ASCENDING, RECOMMENDED};
    }

    static {
        a1[] a1VarArr$values = $values();
        $VALUES = a1VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(a1VarArr$values);
        Companion = new z0();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new ebk.ui.push_opt_in.bottom_sheet.b(25));
    }

    private a1(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        a1[] a1VarArrValues = values();
        a1VarArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.ui.search2.srp.entities.SRPSortType", (Enum[]) a1VarArrValues);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static a1 valueOf(String str) {
        return (a1) Enum.valueOf(a1.class, str);
    }

    public static a1[] values() {
        return (a1[]) $VALUES.clone();
    }
}
