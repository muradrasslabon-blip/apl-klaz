package ebk.ui.search2.srp.entities;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class v0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ v0[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final u0 Companion;
    private final String value;
    public static final v0 ALL = new v0("ALL", 0, "");
    public static final v0 DHL = new v0("DHL", 1, "DHL");
    public static final v0 HERMES = new v0("HERMES", 2, "HERMES");

    private static final /* synthetic */ v0[] $values() {
        return new v0[]{ALL, DHL, HERMES};
    }

    static {
        v0[] v0VarArr$values = $values();
        $VALUES = v0VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(v0VarArr$values);
        Companion = new u0();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new ebk.ui.push_opt_in.bottom_sheet.b(23));
    }

    private v0(String str, int i, String str2) {
        this.value = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        v0[] v0VarArrValues = values();
        v0VarArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.ui.search2.srp.entities.SRPShippingCarrierType", (Enum[]) v0VarArrValues);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static v0 valueOf(String str) {
        return (v0) Enum.valueOf(v0.class, str);
    }

    public static v0[] values() {
        return (v0[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
