package ebk.data.entities.models.payment;

import java.lang.annotation.Annotation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class g6 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ g6[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final f6 Companion;
    private final String rawValue;
    public static final g6 UNKNOWN = new g6("UNKNOWN", 0, "");
    public static final g6 PREDEFINED = new g6("PREDEFINED", 1, "PREDEFINED_SHIPPING");
    public static final g6 INDIVIDUAL = new g6("INDIVIDUAL", 2, "INDIVIDUAL_SHIPPING");

    private static final /* synthetic */ g6[] $values() {
        return new g6[]{UNKNOWN, PREDEFINED, INDIVIDUAL};
    }

    static {
        g6[] g6VarArr$values = $values();
        $VALUES = g6VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(g6VarArr$values);
        Companion = new f6();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new c5(6));
    }

    private g6(String str, int i, String str2) {
        this.rawValue = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return kotlinx.serialization.internal.z0.e("ebk.data.entities.models.payment.PaymentShippingType", values(), new String[]{"", "PREDEFINED_SHIPPING", "INDIVIDUAL_SHIPPING"}, new Annotation[][]{null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static g6 valueOf(String str) {
        return (g6) Enum.valueOf(g6.class, str);
    }

    public static g6[] values() {
        return (g6[]) $VALUES.clone();
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    public final boolean isShippingCostIncluded(Integer num) {
        return this == INDIVIDUAL && num != null && num.intValue() == 0;
    }
}
