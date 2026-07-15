package okhttp3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class p0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ p0[] $VALUES;
    public static final o0 Companion;
    public static final p0 SSL_3_0;
    public static final p0 TLS_1_0;
    public static final p0 TLS_1_1;
    public static final p0 TLS_1_2;
    public static final p0 TLS_1_3;
    private final String javaName;

    static {
        p0 p0Var = new p0("TLS_1_3", 0, "TLSv1.3");
        TLS_1_3 = p0Var;
        p0 p0Var2 = new p0("TLS_1_2", 1, "TLSv1.2");
        TLS_1_2 = p0Var2;
        p0 p0Var3 = new p0("TLS_1_1", 2, "TLSv1.1");
        TLS_1_1 = p0Var3;
        p0 p0Var4 = new p0("TLS_1_0", 3, "TLSv1");
        TLS_1_0 = p0Var4;
        p0 p0Var5 = new p0("SSL_3_0", 4, "SSLv3");
        SSL_3_0 = p0Var5;
        p0[] p0VarArr = {p0Var, p0Var2, p0Var3, p0Var4, p0Var5};
        $VALUES = p0VarArr;
        $ENTRIES = new kotlin.enums.b(p0VarArr);
        Companion = new o0();
    }

    public p0(String str, int i, String str2) {
        this.javaName = str2;
    }

    public static p0 valueOf(String str) {
        return (p0) Enum.valueOf(p0.class, str);
    }

    public static p0[] values() {
        return (p0[]) $VALUES.clone();
    }

    public final String a() {
        return this.javaName;
    }
}
