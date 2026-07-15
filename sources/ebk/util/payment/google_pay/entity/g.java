package ebk.util.payment.google_pay.entity;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class g {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final f Companion;
    public static final g MIN = new g("MIN", 0);
    public static final g FULL = new g("FULL", 1);

    private static final /* synthetic */ g[] $values() {
        return new g[]{MIN, FULL};
    }

    static {
        g[] gVarArr$values = $values();
        $VALUES = gVarArr$values;
        $ENTRIES = io.ktor.http.g0.d(gVarArr$values);
        Companion = new f();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new c(1));
    }

    private g(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        g[] gVarArrValues = values();
        gVarArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.util.payment.google_pay.entity.BillingAddressFormat", (Enum[]) gVarArrValues);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }
}
