package com.adyen.checkout.components.core.internal.analytics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class q {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ q[] $VALUES;
    public static final q API_NATIVE_REDIRECT;
    public static final q API_PAYMENTS;
    public static final q API_PUBLIC_KEY;
    public static final q API_THREEDS2;
    public static final q ENCRYPTION;
    public static final q REDIRECT_FAILED;
    public static final q REDIRECT_PARSE_FAILED;
    public static final q THIRD_PARTY;
    public static final q THREEDS2_CHALLENGE_HANDLING;
    public static final q THREEDS2_FINGERPRINT_CREATION;
    public static final q THREEDS2_FINGERPRINT_HANDLING;
    public static final q THREEDS2_TOKEN_DECODING;
    public static final q THREEDS2_TOKEN_MISSING;
    public static final q THREEDS2_TRANSACTION_CREATION;
    public static final q THREEDS2_TRANSACTION_MISSING;
    private final String errorCode;
    private final a errorType;

    static {
        a aVar = a.REDIRECT;
        q qVar = new q("REDIRECT_FAILED", 0, aVar, "600");
        REDIRECT_FAILED = qVar;
        q qVar2 = new q("REDIRECT_PARSE_FAILED", 1, aVar, "601");
        REDIRECT_PARSE_FAILED = qVar2;
        q qVar3 = new q("ENCRYPTION", 2, a.INTERNAL, "610");
        ENCRYPTION = qVar3;
        q qVar4 = new q("THIRD_PARTY", 3, a.THIRD_PARTY, "611");
        THIRD_PARTY = qVar4;
        a aVar2 = a.API_ERROR;
        q qVar5 = new q("API_PAYMENTS", 4, aVar2, "620");
        API_PAYMENTS = qVar5;
        q qVar6 = new q("API_THREEDS2", 5, aVar2, "622");
        API_THREEDS2 = qVar6;
        q qVar7 = new q("API_PUBLIC_KEY", 6, aVar2, "625");
        API_PUBLIC_KEY = qVar7;
        q qVar8 = new q("API_NATIVE_REDIRECT", 7, aVar2, "626");
        API_NATIVE_REDIRECT = qVar8;
        a aVar3 = a.THREEDS2;
        q qVar9 = new q("THREEDS2_TOKEN_MISSING", 8, aVar3, "701");
        THREEDS2_TOKEN_MISSING = qVar9;
        q qVar10 = new q("THREEDS2_TOKEN_DECODING", 9, aVar3, "704");
        THREEDS2_TOKEN_DECODING = qVar10;
        q qVar11 = new q("THREEDS2_FINGERPRINT_CREATION", 10, aVar3, "705");
        THREEDS2_FINGERPRINT_CREATION = qVar11;
        q qVar12 = new q("THREEDS2_TRANSACTION_CREATION", 11, aVar3, "706");
        THREEDS2_TRANSACTION_CREATION = qVar12;
        q qVar13 = new q("THREEDS2_TRANSACTION_MISSING", 12, aVar3, "707");
        THREEDS2_TRANSACTION_MISSING = qVar13;
        q qVar14 = new q("THREEDS2_FINGERPRINT_HANDLING", 13, aVar3, "708");
        THREEDS2_FINGERPRINT_HANDLING = qVar14;
        q qVar15 = new q("THREEDS2_CHALLENGE_HANDLING", 14, aVar3, "709");
        THREEDS2_CHALLENGE_HANDLING = qVar15;
        q[] qVarArr = {qVar, qVar2, qVar3, qVar4, qVar5, qVar6, qVar7, qVar8, qVar9, qVar10, qVar11, qVar12, qVar13, qVar14, qVar15};
        $VALUES = qVarArr;
        $ENTRIES = new kotlin.enums.b(qVarArr);
    }

    public q(String str, int i, a aVar, String str2) {
        this.errorType = aVar;
        this.errorCode = str2;
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) $VALUES.clone();
    }

    public final String a() {
        return this.errorCode;
    }

    public final a b() {
        return this.errorType;
    }
}
