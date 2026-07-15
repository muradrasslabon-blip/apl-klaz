package com.adyen.checkout.components.core.internal.analytics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a API_ERROR;
    public static final a INTERNAL;
    public static final a REDIRECT;
    public static final a THIRD_PARTY;
    public static final a THREEDS2;
    private final String value;

    static {
        a aVar = new a("REDIRECT", 0, "Redirect");
        REDIRECT = aVar;
        a aVar2 = new a("INTERNAL", 1, "Internal");
        INTERNAL = aVar2;
        a aVar3 = new a("THIRD_PARTY", 2, "ThirdParty");
        THIRD_PARTY = aVar3;
        a aVar4 = new a("API_ERROR", 3, "ApiError");
        API_ERROR = aVar4;
        a aVar5 = new a("THREEDS2", 4, "ThreeDS2");
        THREEDS2 = aVar5;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5};
        $VALUES = aVarArr;
        $ENTRIES = new kotlin.enums.b(aVarArr);
    }

    public a(String str, int i, String str2) {
        this.value = str2;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    public final String a() {
        return this.value;
    }
}
