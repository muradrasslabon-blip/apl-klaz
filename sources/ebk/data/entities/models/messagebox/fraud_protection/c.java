package ebk.data.entities.models.messagebox.fraud_protection;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g(with = d.class)
public final class c {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final b Companion;
    private final String errorType;
    public static final c Unknown = new c("Unknown", 0, "");
    public static final c PhoneNumber = new c("PhoneNumber", 1, "CONTAINS_PHONE_NUMBER");
    public static final c EMail = new c("EMail", 2, "CONTAINS_EMAIL");
    public static final c IBAN = new c("IBAN", 3, "CONTAINS_BANK_DETAILS");

    private static final /* synthetic */ c[] $values() {
        return new c[]{Unknown, PhoneNumber, EMail, IBAN};
    }

    static {
        c[] cVarArr$values = $values();
        $VALUES = cVarArr$values;
        $ENTRIES = g0.d(cVarArr$values);
        Companion = new b();
    }

    private c(String str, int i, String str2) {
        this.errorType = str2;
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    public final String getErrorType() {
        return this.errorType;
    }
}
