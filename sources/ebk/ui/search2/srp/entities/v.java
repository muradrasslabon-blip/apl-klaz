package ebk.ui.search2.srp.entities;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class v {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ v[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final u Companion;
    private final String queryValue;
    public static final v ALL = new v("ALL", 0, "");
    public static final v OFFERED = new v("OFFERED", 1, "OFFERED");
    public static final v WANTED = new v("WANTED", 2, "WANTED");

    private static final /* synthetic */ v[] $values() {
        return new v[]{ALL, OFFERED, WANTED};
    }

    static {
        v[] vVarArr$values = $values();
        $VALUES = vVarArr$values;
        $ENTRIES = io.ktor.http.g0.d(vVarArr$values);
        Companion = new u();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new ebk.ui.push_opt_in.bottom_sheet.b(10));
    }

    private v(String str, int i, String str2) {
        this.queryValue = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        v[] vVarArrValues = values();
        vVarArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.ui.search2.srp.entities.SRPOfferType", (Enum[]) vVarArrValues);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) $VALUES.clone();
    }

    public final String getQueryValue() {
        return this.queryValue;
    }
}
