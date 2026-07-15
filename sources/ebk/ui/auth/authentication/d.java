package ebk.ui.auth.authentication;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final d STEP_1_SELECT_PATH = new d("STEP_1_SELECT_PATH", 0);
    public static final d STEP_1_PASSWORD_CHANGE = new d("STEP_1_PASSWORD_CHANGE", 1);
    public static final d STEP_2_LOGIN = new d("STEP_2_LOGIN", 2);
    public static final d STEP_2_REGISTER = new d("STEP_2_REGISTER", 3);
    public static final d STEP_3_LOGIN_PASSWORD_RESET_CONFLICT = new d("STEP_3_LOGIN_PASSWORD_RESET_CONFLICT", 4);
    public static final d STEP_3_LOGIN_SUSPICIOUS = new d("STEP_3_LOGIN_SUSPICIOUS", 5);
    public static final d STEP_3_LOGIN_BREACHED_PASSWORD = new d("STEP_3_LOGIN_BREACHED_PASSWORD", 6);
    public static final d STEP_3_LOGIN_UNAUTHORIZED_DEVICE = new d("STEP_3_LOGIN_UNAUTHORIZED_DEVICE", 7);
    public static final d STEP_3_FORGOT_PASSWORD = new d("STEP_3_FORGOT_PASSWORD", 8);
    public static final d STEP_3_USER_REGISTRATION_SUCCESS = new d("STEP_3_USER_REGISTRATION_SUCCESS", 9);
    public static final d STEP_3_REGISTER_BLOCKED_EMAIL_DOMAIN = new d("STEP_3_REGISTER_BLOCKED_EMAIL_DOMAIN", 10);
    public static final d STEP_3_LOGIN_BLOCKED_ACCOUNT = new d("STEP_3_LOGIN_BLOCKED_ACCOUNT", 11);
    public static final d STEP_3_LOGIN_ACCOUNT_MARKED_DELETION = new d("STEP_3_LOGIN_ACCOUNT_MARKED_DELETION", 12);
    public static final d STEP_3_LOGIN_UNKNOWN_ERROR = new d("STEP_3_LOGIN_UNKNOWN_ERROR", 13);
    public static final d STEP_4_PASSWORD_FORGOT_SUCCESS = new d("STEP_4_PASSWORD_FORGOT_SUCCESS", 14);
    public static final d STEP_4_CONFIRM_LOGIN = new d("STEP_4_CONFIRM_LOGIN", 15);
    public static final d STEP_4_DENY_LOGIN = new d("STEP_4_DENY_LOGIN", 16);
    public static final d STEP_5_PASSWORD_RESET = new d("STEP_5_PASSWORD_RESET", 17);
    public static final d STEP_5_SEND_NEW_EMAIL = new d("STEP_5_SEND_NEW_EMAIL", 18);

    private static final /* synthetic */ d[] $values() {
        return new d[]{STEP_1_SELECT_PATH, STEP_1_PASSWORD_CHANGE, STEP_2_LOGIN, STEP_2_REGISTER, STEP_3_LOGIN_PASSWORD_RESET_CONFLICT, STEP_3_LOGIN_SUSPICIOUS, STEP_3_LOGIN_BREACHED_PASSWORD, STEP_3_LOGIN_UNAUTHORIZED_DEVICE, STEP_3_FORGOT_PASSWORD, STEP_3_USER_REGISTRATION_SUCCESS, STEP_3_REGISTER_BLOCKED_EMAIL_DOMAIN, STEP_3_LOGIN_BLOCKED_ACCOUNT, STEP_3_LOGIN_ACCOUNT_MARKED_DELETION, STEP_3_LOGIN_UNKNOWN_ERROR, STEP_4_PASSWORD_FORGOT_SUCCESS, STEP_4_CONFIRM_LOGIN, STEP_4_DENY_LOGIN, STEP_5_PASSWORD_RESET, STEP_5_SEND_NEW_EMAIL};
    }

    static {
        d[] dVarArr$values = $values();
        $VALUES = dVarArr$values;
        $ENTRIES = g0.d(dVarArr$values);
    }

    private d(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }
}
