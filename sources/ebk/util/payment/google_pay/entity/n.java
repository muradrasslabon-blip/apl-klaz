package ebk.util.payment.google_pay.entity;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class n {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ n[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final m Companion;
    private final String value;
    public static final n DEFAULT = new n("DEFAULT", 0, "DEFAULT");
    public static final n COMPLETE_IMMEDIATE_PURCHASE = new n("COMPLETE_IMMEDIATE_PURCHASE", 1, "COMPLETE_IMMEDIATE_PURCHASE");

    private static final /* synthetic */ n[] $values() {
        return new n[]{DEFAULT, COMPLETE_IMMEDIATE_PURCHASE};
    }

    static {
        n[] nVarArr$values = $values();
        $VALUES = nVarArr$values;
        $ENTRIES = io.ktor.http.g0.d(nVarArr$values);
        Companion = new m();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new c(5));
    }

    private n(String str, int i, String str2) {
        this.value = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        n[] nVarArrValues = values();
        nVarArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.util.payment.google_pay.entity.CheckoutOption", (Enum[]) nVarArrValues);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
