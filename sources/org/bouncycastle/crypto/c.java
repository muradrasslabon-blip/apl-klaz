package org.bouncycastle.crypto;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    private static final /* synthetic */ c[] $VALUES;
    public static final c AGREEMENT;
    public static final c ANY;
    public static final c AUTHENTICATION;
    public static final c DECRYPTION;
    public static final c ENCRYPTION;
    public static final c KEYGEN;
    public static final c PRF;
    public static final c SIGNING;
    public static final c VERIFICATION;
    public static final c VERIFYING;

    static {
        c cVar = new c("AGREEMENT", 0);
        AGREEMENT = cVar;
        c cVar2 = new c("ENCRYPTION", 1);
        ENCRYPTION = cVar2;
        c cVar3 = new c("DECRYPTION", 2);
        DECRYPTION = cVar3;
        c cVar4 = new c("KEYGEN", 3);
        KEYGEN = cVar4;
        c cVar5 = new c("SIGNING", 4);
        SIGNING = cVar5;
        c cVar6 = new c("VERIFYING", 5);
        VERIFYING = cVar6;
        c cVar7 = new c("AUTHENTICATION", 6);
        AUTHENTICATION = cVar7;
        c cVar8 = new c("VERIFICATION", 7);
        VERIFICATION = cVar8;
        c cVar9 = new c("PRF", 8);
        PRF = cVar9;
        c cVar10 = new c("ANY", 9);
        ANY = cVar10;
        $VALUES = new c[]{cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }
}
