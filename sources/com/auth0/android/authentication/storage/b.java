package com.auth0.android.authentication.storage;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[a.values().length];
        try {
            iArr[a.INVALID_CREDENTIALS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[a.NO_CREDENTIALS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[a.NO_REFRESH_TOKEN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[a.RENEW_FAILED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[a.STORE_FAILED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[a.REVOKE_FAILED.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[a.LARGE_MIN_TTL.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[a.INCOMPATIBLE_DEVICE.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[a.CRYPTO_EXCEPTION.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[a.BIOMETRIC_NO_ACTIVITY.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[a.BIOMETRIC_ERROR_STATUS_UNKNOWN.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr[a.BIOMETRIC_ERROR_UNSUPPORTED.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr[a.BIOMETRIC_ERROR_HW_UNAVAILABLE.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr[a.BIOMETRIC_ERROR_NONE_ENROLLED.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr[a.BIOMETRIC_ERROR_NO_HARDWARE.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr[a.BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr[a.BIOMETRIC_AUTHENTICATION_CHECK_FAILED.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr[a.BIOMETRIC_ERROR_DEVICE_CREDENTIAL_NOT_AVAILABLE.ordinal()] = 18;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr[a.BIOMETRIC_ERROR_STRONG_AND_DEVICE_CREDENTIAL_NOT_AVAILABLE.ordinal()] = 19;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr[a.BIOMETRIC_ERROR_NO_DEVICE_CREDENTIAL.ordinal()] = 20;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr[a.BIOMETRIC_ERROR_NEGATIVE_BUTTON.ordinal()] = 21;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr[a.BIOMETRIC_ERROR_HW_NOT_PRESENT.ordinal()] = 22;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr[a.BIOMETRIC_ERROR_NO_BIOMETRICS.ordinal()] = 23;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr[a.BIOMETRIC_ERROR_USER_CANCELED.ordinal()] = 24;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            iArr[a.BIOMETRIC_ERROR_LOCKOUT_PERMANENT.ordinal()] = 25;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            iArr[a.BIOMETRIC_ERROR_VENDOR.ordinal()] = 26;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            iArr[a.BIOMETRIC_ERROR_LOCKOUT.ordinal()] = 27;
        } catch (NoSuchFieldError unused27) {
        }
        try {
            iArr[a.BIOMETRIC_ERROR_CANCELED.ordinal()] = 28;
        } catch (NoSuchFieldError unused28) {
        }
        try {
            iArr[a.BIOMETRIC_ERROR_NO_SPACE.ordinal()] = 29;
        } catch (NoSuchFieldError unused29) {
        }
        try {
            iArr[a.BIOMETRIC_ERROR_TIMEOUT.ordinal()] = 30;
        } catch (NoSuchFieldError unused30) {
        }
        try {
            iArr[a.BIOMETRIC_ERROR_UNABLE_TO_PROCESS.ordinal()] = 31;
        } catch (NoSuchFieldError unused31) {
        }
        try {
            iArr[a.BIOMETRICS_INVALID_USER.ordinal()] = 32;
        } catch (NoSuchFieldError unused32) {
        }
        try {
            iArr[a.BIOMETRIC_AUTHENTICATION_FAILED.ordinal()] = 33;
        } catch (NoSuchFieldError unused33) {
        }
        try {
            iArr[a.NO_NETWORK.ordinal()] = 34;
        } catch (NoSuchFieldError unused34) {
        }
        try {
            iArr[a.API_ERROR.ordinal()] = 35;
        } catch (NoSuchFieldError unused35) {
        }
        try {
            iArr[a.SSO_EXCHANGE_FAILED.ordinal()] = 36;
        } catch (NoSuchFieldError unused36) {
        }
        try {
            iArr[a.MFA_REQUIRED.ordinal()] = 37;
        } catch (NoSuchFieldError unused37) {
        }
        try {
            iArr[a.DPOP_KEY_MISSING.ordinal()] = 38;
        } catch (NoSuchFieldError unused38) {
        }
        try {
            iArr[a.DPOP_KEY_MISMATCH.ordinal()] = 39;
        } catch (NoSuchFieldError unused39) {
        }
        try {
            iArr[a.DPOP_NOT_CONFIGURED.ordinal()] = 40;
        } catch (NoSuchFieldError unused40) {
        }
        try {
            iArr[a.UNKNOWN_ERROR.ordinal()] = 41;
        } catch (NoSuchFieldError unused41) {
        }
        a = iArr;
    }
}
