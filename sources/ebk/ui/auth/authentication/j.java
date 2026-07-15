package ebk.ui.auth.authentication;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ j[] $VALUES;
    public static final j EMPTY = new j("EMPTY", 0);
    public static final j VALID = new j("VALID", 1);
    public static final j TOO_LONG = new j("TOO_LONG", 2);
    public static final j TOO_SHORT = new j("TOO_SHORT", 3);
    public static final j PHONE_NUMBER_DETECTED = new j("PHONE_NUMBER_DETECTED", 4);
    public static final j EMAIL_DETECTED = new j("EMAIL_DETECTED", 5);
    public static final j KA_DETECTED = new j("KA_DETECTED", 6);
    public static final j PASSWORD_DETECTED = new j("PASSWORD_DETECTED", 7);

    private static final /* synthetic */ j[] $values() {
        return new j[]{EMPTY, VALID, TOO_LONG, TOO_SHORT, PHONE_NUMBER_DETECTED, EMAIL_DETECTED, KA_DETECTED, PASSWORD_DETECTED};
    }

    static {
        j[] jVarArr$values = $values();
        $VALUES = jVarArr$values;
        $ENTRIES = g0.d(jVarArr$values);
    }

    private j(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }
}
