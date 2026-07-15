package com.auth0.android.authentication.storage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final /* synthetic */ a[] $VALUES;
    public static final a API_ERROR;
    public static final a BIOMETRICS_INVALID_USER;
    public static final a BIOMETRIC_AUTHENTICATION_CHECK_FAILED;
    public static final a BIOMETRIC_AUTHENTICATION_FAILED;
    public static final a BIOMETRIC_ERROR_CANCELED;
    public static final a BIOMETRIC_ERROR_DEVICE_CREDENTIAL_NOT_AVAILABLE;
    public static final a BIOMETRIC_ERROR_HW_NOT_PRESENT;
    public static final a BIOMETRIC_ERROR_HW_UNAVAILABLE;
    public static final a BIOMETRIC_ERROR_LOCKOUT;
    public static final a BIOMETRIC_ERROR_LOCKOUT_PERMANENT;
    public static final a BIOMETRIC_ERROR_NEGATIVE_BUTTON;
    public static final a BIOMETRIC_ERROR_NONE_ENROLLED;
    public static final a BIOMETRIC_ERROR_NO_BIOMETRICS;
    public static final a BIOMETRIC_ERROR_NO_DEVICE_CREDENTIAL;
    public static final a BIOMETRIC_ERROR_NO_HARDWARE;
    public static final a BIOMETRIC_ERROR_NO_SPACE;
    public static final a BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED;
    public static final a BIOMETRIC_ERROR_STATUS_UNKNOWN;
    public static final a BIOMETRIC_ERROR_STRONG_AND_DEVICE_CREDENTIAL_NOT_AVAILABLE;
    public static final a BIOMETRIC_ERROR_TIMEOUT;
    public static final a BIOMETRIC_ERROR_UNABLE_TO_PROCESS;
    public static final a BIOMETRIC_ERROR_UNSUPPORTED;
    public static final a BIOMETRIC_ERROR_USER_CANCELED;
    public static final a BIOMETRIC_ERROR_VENDOR;
    public static final a BIOMETRIC_NO_ACTIVITY;
    public static final a CRYPTO_EXCEPTION;
    public static final a DPOP_KEY_MISMATCH;
    public static final a DPOP_KEY_MISSING;
    public static final a DPOP_NOT_CONFIGURED;
    public static final a INCOMPATIBLE_DEVICE;
    public static final a INVALID_CREDENTIALS;
    public static final a LARGE_MIN_TTL;
    public static final a MFA_REQUIRED;
    public static final a NO_CREDENTIALS;
    public static final a NO_NETWORK;
    public static final a NO_REFRESH_TOKEN;
    public static final a RENEW_FAILED;
    public static final a REVOKE_FAILED;
    public static final a SSO_EXCHANGE_FAILED;
    public static final a STORE_FAILED;
    public static final a UNKNOWN_ERROR;

    static {
        a aVar = new a("INVALID_CREDENTIALS", 0);
        INVALID_CREDENTIALS = aVar;
        a aVar2 = new a("NO_CREDENTIALS", 1);
        NO_CREDENTIALS = aVar2;
        a aVar3 = new a("NO_REFRESH_TOKEN", 2);
        NO_REFRESH_TOKEN = aVar3;
        a aVar4 = new a("RENEW_FAILED", 3);
        RENEW_FAILED = aVar4;
        a aVar5 = new a("STORE_FAILED", 4);
        STORE_FAILED = aVar5;
        a aVar6 = new a("REVOKE_FAILED", 5);
        REVOKE_FAILED = aVar6;
        a aVar7 = new a("LARGE_MIN_TTL", 6);
        LARGE_MIN_TTL = aVar7;
        a aVar8 = new a("INCOMPATIBLE_DEVICE", 7);
        INCOMPATIBLE_DEVICE = aVar8;
        a aVar9 = new a("CRYPTO_EXCEPTION", 8);
        CRYPTO_EXCEPTION = aVar9;
        a aVar10 = new a("BIOMETRIC_NO_ACTIVITY", 9);
        BIOMETRIC_NO_ACTIVITY = aVar10;
        a aVar11 = new a("BIOMETRIC_ERROR_STATUS_UNKNOWN", 10);
        BIOMETRIC_ERROR_STATUS_UNKNOWN = aVar11;
        a aVar12 = new a("BIOMETRIC_ERROR_UNSUPPORTED", 11);
        BIOMETRIC_ERROR_UNSUPPORTED = aVar12;
        a aVar13 = new a("BIOMETRIC_ERROR_HW_UNAVAILABLE", 12);
        BIOMETRIC_ERROR_HW_UNAVAILABLE = aVar13;
        a aVar14 = new a("BIOMETRIC_ERROR_NONE_ENROLLED", 13);
        BIOMETRIC_ERROR_NONE_ENROLLED = aVar14;
        a aVar15 = new a("BIOMETRIC_ERROR_NO_HARDWARE", 14);
        BIOMETRIC_ERROR_NO_HARDWARE = aVar15;
        a aVar16 = new a("BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED", 15);
        BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED = aVar16;
        a aVar17 = new a("BIOMETRIC_ERROR_DEVICE_CREDENTIAL_NOT_AVAILABLE", 16);
        BIOMETRIC_ERROR_DEVICE_CREDENTIAL_NOT_AVAILABLE = aVar17;
        a aVar18 = new a("BIOMETRIC_ERROR_STRONG_AND_DEVICE_CREDENTIAL_NOT_AVAILABLE", 17);
        BIOMETRIC_ERROR_STRONG_AND_DEVICE_CREDENTIAL_NOT_AVAILABLE = aVar18;
        a aVar19 = new a("BIOMETRIC_AUTHENTICATION_CHECK_FAILED", 18);
        BIOMETRIC_AUTHENTICATION_CHECK_FAILED = aVar19;
        a aVar20 = new a("BIOMETRIC_ERROR_NO_DEVICE_CREDENTIAL", 19);
        BIOMETRIC_ERROR_NO_DEVICE_CREDENTIAL = aVar20;
        a aVar21 = new a("BIOMETRIC_ERROR_NEGATIVE_BUTTON", 20);
        BIOMETRIC_ERROR_NEGATIVE_BUTTON = aVar21;
        a aVar22 = new a("BIOMETRIC_ERROR_HW_NOT_PRESENT", 21);
        BIOMETRIC_ERROR_HW_NOT_PRESENT = aVar22;
        a aVar23 = new a("BIOMETRIC_ERROR_NO_BIOMETRICS", 22);
        BIOMETRIC_ERROR_NO_BIOMETRICS = aVar23;
        a aVar24 = new a("BIOMETRIC_ERROR_USER_CANCELED", 23);
        BIOMETRIC_ERROR_USER_CANCELED = aVar24;
        a aVar25 = new a("BIOMETRIC_ERROR_LOCKOUT_PERMANENT", 24);
        BIOMETRIC_ERROR_LOCKOUT_PERMANENT = aVar25;
        a aVar26 = new a("BIOMETRIC_ERROR_VENDOR", 25);
        BIOMETRIC_ERROR_VENDOR = aVar26;
        a aVar27 = new a("BIOMETRIC_ERROR_LOCKOUT", 26);
        BIOMETRIC_ERROR_LOCKOUT = aVar27;
        a aVar28 = new a("BIOMETRIC_ERROR_CANCELED", 27);
        BIOMETRIC_ERROR_CANCELED = aVar28;
        a aVar29 = new a("BIOMETRIC_ERROR_NO_SPACE", 28);
        BIOMETRIC_ERROR_NO_SPACE = aVar29;
        a aVar30 = new a("BIOMETRIC_ERROR_TIMEOUT", 29);
        BIOMETRIC_ERROR_TIMEOUT = aVar30;
        a aVar31 = new a("BIOMETRIC_ERROR_UNABLE_TO_PROCESS", 30);
        BIOMETRIC_ERROR_UNABLE_TO_PROCESS = aVar31;
        a aVar32 = new a("BIOMETRICS_INVALID_USER", 31);
        BIOMETRICS_INVALID_USER = aVar32;
        a aVar33 = new a("BIOMETRIC_AUTHENTICATION_FAILED", 32);
        BIOMETRIC_AUTHENTICATION_FAILED = aVar33;
        a aVar34 = new a("NO_NETWORK", 33);
        NO_NETWORK = aVar34;
        a aVar35 = new a("API_ERROR", 34);
        API_ERROR = aVar35;
        a aVar36 = new a("SSO_EXCHANGE_FAILED", 35);
        SSO_EXCHANGE_FAILED = aVar36;
        a aVar37 = new a("MFA_REQUIRED", 36);
        MFA_REQUIRED = aVar37;
        a aVar38 = new a("DPOP_KEY_MISSING", 37);
        DPOP_KEY_MISSING = aVar38;
        a aVar39 = new a("DPOP_KEY_MISMATCH", 38);
        DPOP_KEY_MISMATCH = aVar39;
        a aVar40 = new a("DPOP_NOT_CONFIGURED", 39);
        DPOP_NOT_CONFIGURED = aVar40;
        a aVar41 = new a("UNKNOWN_ERROR", 40);
        UNKNOWN_ERROR = aVar41;
        $VALUES = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, aVar16, aVar17, aVar18, aVar19, aVar20, aVar21, aVar22, aVar23, aVar24, aVar25, aVar26, aVar27, aVar28, aVar29, aVar30, aVar31, aVar32, aVar33, aVar34, aVar35, aVar36, aVar37, aVar38, aVar39, aVar40, aVar41};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }
}
