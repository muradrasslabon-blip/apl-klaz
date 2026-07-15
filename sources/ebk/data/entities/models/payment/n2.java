package ebk.data.entities.models.payment;

import java.lang.annotation.Annotation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class n2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ n2[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final m2 Companion;
    private final String rawValue;
    public static final n2 UNKNOWN = new n2("UNKNOWN", 0, "");
    public static final n2 SEPA = new n2("SEPA", 1, "SEPA");
    public static final n2 CREDITCARD = new n2("CREDITCARD", 2, "CREDITCARD");
    public static final n2 GOOGLE_PAY = new n2("GOOGLE_PAY", 3, "GOOGLE_PAY");
    public static final n2 KLARNA_PAY_NOW = new n2("KLARNA_PAY_NOW", 4, "KLARNA_PAYNOW");

    private static final /* synthetic */ n2[] $values() {
        return new n2[]{UNKNOWN, SEPA, CREDITCARD, GOOGLE_PAY, KLARNA_PAY_NOW};
    }

    static {
        n2[] n2VarArr$values = $values();
        $VALUES = n2VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(n2VarArr$values);
        Companion = new m2();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new ebk.data.entities.models.multiple_startpage.g(19));
    }

    private n2(String str, int i, String str2) {
        this.rawValue = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return kotlinx.serialization.internal.z0.e("ebk.data.entities.models.payment.PaymentMethod", values(), new String[]{"", "SEPA", "CREDITCARD", "GOOGLE_PAY", "KLARNA_PAYNOW"}, new Annotation[][]{null, null, null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static n2 valueOf(String str) {
        return (n2) Enum.valueOf(n2.class, str);
    }

    public static n2[] values() {
        return (n2[]) $VALUES.clone();
    }

    public final String getRawValue() {
        return this.rawValue;
    }
}
