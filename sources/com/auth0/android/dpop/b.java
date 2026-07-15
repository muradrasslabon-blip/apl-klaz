package com.auth0.android.dpop;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    private static final /* synthetic */ b[] $VALUES;
    public static final b KEY_GENERATION_ERROR;
    public static final b KEY_PAIR_NOT_FOUND;
    public static final b KEY_STORE_ERROR;
    public static final b MALFORMED_URL;
    public static final b SIGNING_ERROR;
    public static final b UNKNOWN_ERROR;
    public static final b UNSUPPORTED_ERROR;

    static {
        b bVar = new b("UNSUPPORTED_ERROR", 0);
        UNSUPPORTED_ERROR = bVar;
        b bVar2 = new b("KEY_GENERATION_ERROR", 1);
        KEY_GENERATION_ERROR = bVar2;
        b bVar3 = new b("KEY_STORE_ERROR", 2);
        KEY_STORE_ERROR = bVar3;
        b bVar4 = new b("SIGNING_ERROR", 3);
        SIGNING_ERROR = bVar4;
        b bVar5 = new b("MALFORMED_URL", 4);
        MALFORMED_URL = bVar5;
        b bVar6 = new b("KEY_PAIR_NOT_FOUND", 5);
        KEY_PAIR_NOT_FOUND = bVar6;
        b bVar7 = new b("UNKNOWN_ERROR", 6);
        UNKNOWN_ERROR = bVar7;
        $VALUES = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}
