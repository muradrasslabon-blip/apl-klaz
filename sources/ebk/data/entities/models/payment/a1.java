package ebk.data.entities.models.payment;

import java.lang.annotation.Annotation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class a1 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ a1[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final z0 Companion;
    private final String rawValue;
    public static final a1 BUY_NOW = new a1("BUY_NOW", 0, "BUY_NOW");
    public static final a1 NEGOTIATION = new a1("NEGOTIATION", 1, "NEGOTIATION");

    private static final /* synthetic */ a1[] $values() {
        return new a1[]{BUY_NOW, NEGOTIATION};
    }

    static {
        a1[] a1VarArr$values = $values();
        $VALUES = a1VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(a1VarArr$values);
        Companion = new z0();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new ebk.data.entities.models.multiple_startpage.g(11));
    }

    private a1(String str, int i, String str2) {
        this.rawValue = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return kotlinx.serialization.internal.z0.e("ebk.data.entities.models.payment.PaymentCheckoutFlowType", values(), new String[]{"BUY_NOW", "NEGOTIATION"}, new Annotation[][]{null, null});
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

    public final String getRawValue() {
        return this.rawValue;
    }
}
