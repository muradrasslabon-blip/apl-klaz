package com.adyen.checkout.card.internal.util;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b INVALID_ILLEGAL_CHARACTERS;
    public static final b INVALID_LUHN_CHECK;
    public static final b INVALID_OTHER_REASON;
    public static final b INVALID_TOO_LONG;
    public static final b INVALID_TOO_SHORT;
    public static final b INVALID_UNSUPPORTED_BRAND;
    public static final b VALID;

    static {
        b bVar = new b("VALID", 0);
        VALID = bVar;
        b bVar2 = new b("INVALID_ILLEGAL_CHARACTERS", 1);
        INVALID_ILLEGAL_CHARACTERS = bVar2;
        b bVar3 = new b("INVALID_LUHN_CHECK", 2);
        INVALID_LUHN_CHECK = bVar3;
        b bVar4 = new b("INVALID_TOO_SHORT", 3);
        INVALID_TOO_SHORT = bVar4;
        b bVar5 = new b("INVALID_TOO_LONG", 4);
        INVALID_TOO_LONG = bVar5;
        b bVar6 = new b("INVALID_UNSUPPORTED_BRAND", 5);
        INVALID_UNSUPPORTED_BRAND = bVar6;
        b bVar7 = new b("INVALID_OTHER_REASON", 6);
        INVALID_OTHER_REASON = bVar7;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7};
        $VALUES = bVarArr;
        $ENTRIES = new kotlin.enums.b(bVarArr);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}
