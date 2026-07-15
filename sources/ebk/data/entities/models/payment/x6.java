package ebk.data.entities.models.payment;

import java.lang.annotation.Annotation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class x6 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ x6[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final w6 Companion;
    public static final x6 UNKNOWN = new x6("UNKNOWN", 0);
    public static final x6 SIMPLE_VALIDATION = new x6("SIMPLE_VALIDATION", 1);
    public static final x6 NAME_VALIDATION = new x6("NAME_VALIDATION", 2);
    public static final x6 PHONE_VALIDATION = new x6("PHONE_VALIDATION", 3);
    public static final x6 VERIFIED_PHONE_VALIDATION = new x6("VERIFIED_PHONE_VALIDATION", 4);
    public static final x6 ADDRESS_VALIDATION = new x6("ADDRESS_VALIDATION", 5);
    public static final x6 ADVANCED_VERIFICATION = new x6("ADVANCED_VERIFICATION", 6);

    private static final /* synthetic */ x6[] $values() {
        return new x6[]{UNKNOWN, SIMPLE_VALIDATION, NAME_VALIDATION, PHONE_VALIDATION, VERIFIED_PHONE_VALIDATION, ADDRESS_VALIDATION, ADVANCED_VERIFICATION};
    }

    static {
        x6[] x6VarArr$values = $values();
        $VALUES = x6VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(x6VarArr$values);
        Companion = new w6();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new c5(11));
    }

    private x6(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return kotlinx.serialization.internal.z0.e("ebk.data.entities.models.payment.PaymentVerificationKycRequirementType", values(), new String[]{null, "SIMPLE_VALIDATION", "NAME_VALIDATION", "PHONE_VALIDATION", "VERIFIED_PHONE_VALIDATION", "ADDRESS_VALIDATION", "ADVANCED_VERIFICATION"}, new Annotation[][]{null, null, null, null, null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static x6 valueOf(String str) {
        return (x6) Enum.valueOf(x6.class, str);
    }

    public static x6[] values() {
        return (x6[]) $VALUES.clone();
    }
}
