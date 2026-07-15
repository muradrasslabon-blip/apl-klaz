package ebk.ui.search2.srp.entities;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class b0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b0[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final a0 Companion;
    private final String value;
    public static final b0 ALL = new b0("ALL", 0, "");
    public static final b0 PRIVATE = new b0("PRIVATE", 1, "PRIVATE");
    public static final b0 COMMERCIAL = new b0("COMMERCIAL", 2, "COMMERCIAL");

    private static final /* synthetic */ b0[] $values() {
        return new b0[]{ALL, PRIVATE, COMMERCIAL};
    }

    static {
        b0[] b0VarArr$values = $values();
        $VALUES = b0VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(b0VarArr$values);
        Companion = new a0();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new ebk.ui.push_opt_in.bottom_sheet.b(12));
    }

    private b0(String str, int i, String str2) {
        this.value = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        b0[] b0VarArrValues = values();
        b0VarArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.ui.search2.srp.entities.SRPPosterType", (Enum[]) b0VarArrValues);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static b0 valueOf(String str) {
        return (b0) Enum.valueOf(b0.class, str);
    }

    public static b0[] values() {
        return (b0[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
