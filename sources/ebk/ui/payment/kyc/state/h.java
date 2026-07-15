package ebk.ui.payment.kyc.state;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ h[] $VALUES;
    public static final h LOADING = new h("LOADING", 0);
    public static final h BANK_AND_PHONE = new h("BANK_AND_PHONE", 1);
    public static final h IDENTITY = new h("IDENTITY", 2);
    public static final h FULL_FORM = new h("FULL_FORM", 3);
    public static final h PHONE_VERIFICATION = new h("PHONE_VERIFICATION", 4);
    public static final h OUTRO = new h("OUTRO", 5);
    public static final h UPDATE = new h("UPDATE", 6);
    public static final h VERIFICATION_SUCCESS = new h("VERIFICATION_SUCCESS", 7);

    private static final /* synthetic */ h[] $values() {
        return new h[]{LOADING, BANK_AND_PHONE, IDENTITY, FULL_FORM, PHONE_VERIFICATION, OUTRO, UPDATE, VERIFICATION_SUCCESS};
    }

    static {
        h[] hVarArr$values = $values();
        $VALUES = hVarArr$values;
        $ENTRIES = g0.d(hVarArr$values);
    }

    private h(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) $VALUES.clone();
    }
}
