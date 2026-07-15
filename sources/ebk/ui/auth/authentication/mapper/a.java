package ebk.ui.auth.authentication.mapper;

import ebk.ui.auth.authentication.c;
import ebk.ui.auth.authentication.d;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[d.values().length];
        try {
            iArr[d.STEP_1_SELECT_PATH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[d.STEP_1_PASSWORD_CHANGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[d.STEP_2_LOGIN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[d.STEP_2_REGISTER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[d.STEP_3_LOGIN_PASSWORD_RESET_CONFLICT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[d.STEP_3_LOGIN_SUSPICIOUS.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[d.STEP_3_LOGIN_BREACHED_PASSWORD.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[d.STEP_3_LOGIN_UNAUTHORIZED_DEVICE.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[d.STEP_3_FORGOT_PASSWORD.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[d.STEP_3_USER_REGISTRATION_SUCCESS.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[d.STEP_3_REGISTER_BLOCKED_EMAIL_DOMAIN.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr[d.STEP_3_LOGIN_BLOCKED_ACCOUNT.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr[d.STEP_3_LOGIN_ACCOUNT_MARKED_DELETION.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr[d.STEP_3_LOGIN_UNKNOWN_ERROR.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr[d.STEP_4_CONFIRM_LOGIN.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr[d.STEP_4_DENY_LOGIN.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr[d.STEP_4_PASSWORD_FORGOT_SUCCESS.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr[d.STEP_5_PASSWORD_RESET.ordinal()] = 18;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr[d.STEP_5_SEND_NEW_EMAIL.ordinal()] = 19;
        } catch (NoSuchFieldError unused19) {
        }
        a = iArr;
        int[] iArr2 = new int[c.values().length];
        try {
            iArr2[c.AUTHENTICATION_STARTED_FROM_BOTTOM_SHEET_POSTAD.ordinal()] = 1;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr2[c.AUTHENTICATION_STARTED_FROM_ACTION_CONTACT_POSTER_MAIL.ordinal()] = 2;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr2[c.AUTHENTICATION_STARTED_FROM_ACTION_CONTACT_POSTER_PHONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr2[c.AUTHENTICATION_STARTED_FROM_ACTION_CONTACT_OPTIONS.ordinal()] = 4;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr2[c.AUTHENTICATION_STARTED_FROM_ACTION_FOLLOW_USER.ordinal()] = 5;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            iArr2[c.AUTHENTICATION_STARTED_FROM_ACTION_GOTO_SAVED_SEARCHES.ordinal()] = 6;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            iArr2[c.AUTHENTICATION_STARTED_FROM_ACTION_SAVE_A_SEARCH.ordinal()] = 7;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            iArr2[c.AUTHENTICATION_STARTED_FROM_ACTION_ADD_TO_WATCHLIST.ordinal()] = 8;
        } catch (NoSuchFieldError unused27) {
        }
        try {
            iArr2[c.AUTHENTICATION_STARTED_FROM_ACTION_MAKE_OFFER.ordinal()] = 9;
        } catch (NoSuchFieldError unused28) {
        }
        try {
            iArr2[c.AUTHENTICATION_STARTED_FROM_ACTION_BUY_NOW.ordinal()] = 10;
        } catch (NoSuchFieldError unused29) {
        }
        try {
            iArr2[c.AUTHENTICATION_STARTED_FROM_BOTTOM_SHEET_MYADS.ordinal()] = 11;
        } catch (NoSuchFieldError unused30) {
        }
        try {
            iArr2[c.AUTHENTICATION_STARTED_FROM_BOTTOM_SHEET_PROFILE.ordinal()] = 12;
        } catch (NoSuchFieldError unused31) {
        }
        try {
            iArr2[c.AUTHENTICATION_STARTED_FROM_ACTION_FLAG_AD.ordinal()] = 13;
        } catch (NoSuchFieldError unused32) {
        }
        try {
            iArr2[c.AUTHENTICATION_STARTED_FROM_BOTTOM_SHEET_MESSAGES.ordinal()] = 14;
        } catch (NoSuchFieldError unused33) {
        }
        b = iArr2;
    }
}
