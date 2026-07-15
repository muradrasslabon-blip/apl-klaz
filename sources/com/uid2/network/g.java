package com.uid2.network;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    public static final g CLIENT_ERROR;
    public static final f Companion;
    public static final g EXPIRED_TOKEN;
    public static final g INVALID_TOKEN;
    public static final g OPT_OUT;
    public static final g SUCCESS;
    public static final g UNAUTHORIZED;
    private final String text;

    static {
        g gVar = new g("SUCCESS", 0, "success");
        SUCCESS = gVar;
        g gVar2 = new g("OPT_OUT", 1, "optout");
        OPT_OUT = gVar2;
        g gVar3 = new g("EXPIRED_TOKEN", 2, "expired_token");
        EXPIRED_TOKEN = gVar3;
        g gVar4 = new g("CLIENT_ERROR", 3, "client_error");
        CLIENT_ERROR = gVar4;
        g gVar5 = new g("INVALID_TOKEN", 4, "invalid_token");
        INVALID_TOKEN = gVar5;
        g gVar6 = new g("UNAUTHORIZED", 5, "unauthorized");
        UNAUTHORIZED = gVar6;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4, gVar5, gVar6};
        $VALUES = gVarArr;
        $ENTRIES = new kotlin.enums.b(gVarArr);
        Companion = new f();
    }

    public g(String str, int i, String str2) {
        this.text = str2;
    }

    public static kotlin.enums.a b() {
        return $ENTRIES;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }
}
