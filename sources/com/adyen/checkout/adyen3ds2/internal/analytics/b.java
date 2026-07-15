package com.adyen.checkout.adyen3ds2.internal.analytics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b CHALLENGE_COMPLETED;
    public static final b CHALLENGE_DATA_SENT;
    public static final b CHALLENGE_DISPLAYED;
    public static final b FINGERPRINT_COMPLETED;
    public static final b FINGERPRINT_DATA_SENT;
    private final String value;

    static {
        b bVar = new b("FINGERPRINT_DATA_SENT", 0, "fingerprintDataSentMobile");
        FINGERPRINT_DATA_SENT = bVar;
        b bVar2 = new b("FINGERPRINT_COMPLETED", 1, "fingerprintCompleted");
        FINGERPRINT_COMPLETED = bVar2;
        b bVar3 = new b("CHALLENGE_DATA_SENT", 2, "challengeDataSentMobile");
        CHALLENGE_DATA_SENT = bVar3;
        b bVar4 = new b("CHALLENGE_DISPLAYED", 3, "challengeDisplayed");
        CHALLENGE_DISPLAYED = bVar4;
        b bVar5 = new b("CHALLENGE_COMPLETED", 4, "challengeCompleted");
        CHALLENGE_COMPLETED = bVar5;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5};
        $VALUES = bVarArr;
        $ENTRIES = new kotlin.enums.b(bVarArr);
    }

    public b(String str, int i, String str2) {
        this.value = str2;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    public final String a() {
        return this.value;
    }
}
