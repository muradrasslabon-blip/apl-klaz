package okhttp3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ c0[] $VALUES;
    public static final b0 Companion;
    public static final c0 H2_PRIOR_KNOWLEDGE;
    public static final c0 HTTP_1_0;
    public static final c0 HTTP_1_1;
    public static final c0 HTTP_2;
    public static final c0 HTTP_3;
    public static final c0 QUIC;

    @kotlin.c
    public static final c0 SPDY_3;
    private final String protocol;

    static {
        c0 c0Var = new c0("HTTP_1_0", 0, "http/1.0");
        HTTP_1_0 = c0Var;
        c0 c0Var2 = new c0("HTTP_1_1", 1, "http/1.1");
        HTTP_1_1 = c0Var2;
        c0 c0Var3 = new c0("SPDY_3", 2, "spdy/3.1");
        SPDY_3 = c0Var3;
        c0 c0Var4 = new c0("HTTP_2", 3, "h2");
        HTTP_2 = c0Var4;
        c0 c0Var5 = new c0("H2_PRIOR_KNOWLEDGE", 4, "h2_prior_knowledge");
        H2_PRIOR_KNOWLEDGE = c0Var5;
        c0 c0Var6 = new c0("QUIC", 5, "quic");
        QUIC = c0Var6;
        c0 c0Var7 = new c0("HTTP_3", 6, "h3");
        HTTP_3 = c0Var7;
        c0[] c0VarArr = {c0Var, c0Var2, c0Var3, c0Var4, c0Var5, c0Var6, c0Var7};
        $VALUES = c0VarArr;
        $ENTRIES = new kotlin.enums.b(c0VarArr);
        Companion = new b0();
    }

    public c0(String str, int i, String str2) {
        this.protocol = str2;
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.protocol;
    }
}
