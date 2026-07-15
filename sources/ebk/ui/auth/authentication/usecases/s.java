package ebk.ui.auth.authentication.usecases;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class s {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ebk.ui.auth.authentication.d.values().length];
        try {
            iArr[ebk.ui.auth.authentication.d.STEP_1_SELECT_PATH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ebk.ui.auth.authentication.d.STEP_1_PASSWORD_CHANGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ebk.ui.auth.authentication.d.STEP_2_LOGIN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ebk.ui.auth.authentication.d.STEP_2_REGISTER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ebk.ui.auth.authentication.d.STEP_3_LOGIN_PASSWORD_RESET_CONFLICT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[ebk.ui.auth.authentication.d.STEP_3_LOGIN_BREACHED_PASSWORD.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[ebk.ui.auth.authentication.d.STEP_3_LOGIN_SUSPICIOUS.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[ebk.ui.auth.authentication.d.STEP_3_LOGIN_UNAUTHORIZED_DEVICE.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[ebk.ui.auth.authentication.d.STEP_3_FORGOT_PASSWORD.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[ebk.ui.auth.authentication.d.STEP_3_USER_REGISTRATION_SUCCESS.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[ebk.ui.auth.authentication.d.STEP_3_REGISTER_BLOCKED_EMAIL_DOMAIN.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr[ebk.ui.auth.authentication.d.STEP_3_LOGIN_BLOCKED_ACCOUNT.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr[ebk.ui.auth.authentication.d.STEP_3_LOGIN_ACCOUNT_MARKED_DELETION.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr[ebk.ui.auth.authentication.d.STEP_4_PASSWORD_FORGOT_SUCCESS.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr[ebk.ui.auth.authentication.d.STEP_4_CONFIRM_LOGIN.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr[ebk.ui.auth.authentication.d.STEP_4_DENY_LOGIN.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr[ebk.ui.auth.authentication.d.STEP_5_PASSWORD_RESET.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr[ebk.ui.auth.authentication.d.STEP_3_LOGIN_UNKNOWN_ERROR.ordinal()] = 18;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr[ebk.ui.auth.authentication.d.STEP_5_SEND_NEW_EMAIL.ordinal()] = 19;
        } catch (NoSuchFieldError unused19) {
        }
        a = iArr;
    }
}
