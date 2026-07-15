package ebk.util.payment.google_pay.entity;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class e {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final d Companion;
    public static final e AMEX = new e("AMEX", 0);
    public static final e DISCOVER = new e("DISCOVER", 1);
    public static final e INTERAC = new e("INTERAC", 2);
    public static final e JCB = new e("JCB", 3);
    public static final e MASTERCARD = new e("MASTERCARD", 4);
    public static final e VISA = new e("VISA", 5);

    private static final /* synthetic */ e[] $values() {
        return new e[]{AMEX, DISCOVER, INTERAC, JCB, MASTERCARD, VISA};
    }

    static {
        e[] eVarArr$values = $values();
        $VALUES = eVarArr$values;
        $ENTRIES = io.ktor.http.g0.d(eVarArr$values);
        Companion = new d();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new c(0));
    }

    private e(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        e[] eVarArrValues = values();
        eVarArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.util.payment.google_pay.entity.AllowedCardNetworks", (Enum[]) eVarArrValues);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
