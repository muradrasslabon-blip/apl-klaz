package ebk.util.payment.google_pay.entity;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class j1 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ j1[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final i1 Companion;
    private final String value;
    public static final j1 NOT_CURRENTLY_KNOWN = new j1("NOT_CURRENTLY_KNOWN", 0, "NOT_CURRENTLY_KNOWN");
    public static final j1 ESTIMATED = new j1("ESTIMATED", 1, "ESTIMATED");
    public static final j1 FINAL = new j1("FINAL", 2, "FINAL");

    private static final /* synthetic */ j1[] $values() {
        return new j1[]{NOT_CURRENTLY_KNOWN, ESTIMATED, FINAL};
    }

    static {
        j1[] j1VarArr$values = $values();
        $VALUES = j1VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(j1VarArr$values);
        Companion = new i1();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new c(12));
    }

    private j1(String str, int i, String str2) {
        this.value = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        j1[] j1VarArrValues = values();
        j1VarArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.util.payment.google_pay.entity.TotalPriceStatus", (Enum[]) j1VarArrValues);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static j1 valueOf(String str) {
        return (j1) Enum.valueOf(j1.class, str);
    }

    public static j1[] values() {
        return (j1[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
