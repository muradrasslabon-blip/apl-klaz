package ebk.data.entities.models.payment;

import java.lang.annotation.Annotation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class g2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ g2[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final f2 Companion;
    public static final g2 UNKNOWN = new g2("UNKNOWN", 0);
    public static final g2 ROSEBUD = new g2("ROSEBUD", 1);
    public static final g2 ADDRESS = new g2("ADDRESS", 2);
    public static final g2 BIRTHDATE = new g2("BIRTHDATE", 3);
    public static final g2 NAME = new g2("NAME", 4);
    public static final g2 PHONE_NUMBER = new g2("PHONE_NUMBER", 5);
    public static final g2 BANK_ACCOUNT = new g2("BANK_ACCOUNT", 6);
    public static final g2 PERSONAL_ID = new g2("PERSONAL_ID", 7);
    public static final g2 VERIFIED_PHONE_NUMBER = new g2("VERIFIED_PHONE_NUMBER", 8);
    public static final g2 VERIFIED_BANK_ACCOUNT = new g2("VERIFIED_BANK_ACCOUNT", 9);
    public static final g2 ADVANCED_VERIFICATION = new g2("ADVANCED_VERIFICATION", 10);
    public static final g2 CONTACT_INFORMATION = new g2("CONTACT_INFORMATION", 11);

    private static final /* synthetic */ g2[] $values() {
        return new g2[]{UNKNOWN, ROSEBUD, ADDRESS, BIRTHDATE, NAME, PHONE_NUMBER, BANK_ACCOUNT, PERSONAL_ID, VERIFIED_PHONE_NUMBER, VERIFIED_BANK_ACCOUNT, ADVANCED_VERIFICATION, CONTACT_INFORMATION};
    }

    static {
        g2[] g2VarArr$values = $values();
        $VALUES = g2VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(g2VarArr$values);
        Companion = new f2();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new ebk.data.entities.models.multiple_startpage.g(17));
    }

    private g2(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return kotlinx.serialization.internal.z0.e("ebk.data.entities.models.payment.PaymentKycRequirement", values(), new String[]{null, "Rosebud", "ADDRESS", "BIRTHDATE", "NAME", "PHONE_NUMBER", "BANK_ACCOUNT", "PERSONAL_ID", "VERIFIED_PHONE_NUMBER", "VERIFIED_BANK_ACCOUNT", "ADVANCED_VERIFICATION", "CONTACT_INFORMATION"}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static g2 valueOf(String str) {
        return (g2) Enum.valueOf(g2.class, str);
    }

    public static g2[] values() {
        return (g2[]) $VALUES.clone();
    }
}
