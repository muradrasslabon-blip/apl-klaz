package com.adyen.checkout.card.internal.util;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a INVALID_OTHER_REASON;
    public static final a INVALID_TOO_FAR_IN_THE_FUTURE;
    public static final a INVALID_TOO_OLD;
    public static final a VALID;
    public static final a VALID_NOT_REQUIRED;

    static {
        a aVar = new a("VALID", 0);
        VALID = aVar;
        a aVar2 = new a("VALID_NOT_REQUIRED", 1);
        VALID_NOT_REQUIRED = aVar2;
        a aVar3 = new a("INVALID_TOO_FAR_IN_THE_FUTURE", 2);
        INVALID_TOO_FAR_IN_THE_FUTURE = aVar3;
        a aVar4 = new a("INVALID_TOO_OLD", 3);
        INVALID_TOO_OLD = aVar4;
        a aVar5 = new a("INVALID_OTHER_REASON", 4);
        INVALID_OTHER_REASON = aVar5;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5};
        $VALUES = aVarArr;
        $ENTRIES = new kotlin.enums.b(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }
}
