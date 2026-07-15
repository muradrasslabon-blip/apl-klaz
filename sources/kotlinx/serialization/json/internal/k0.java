package kotlinx.serialization.json.internal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ k0[] $VALUES;
    public static final k0 LIST;
    public static final k0 MAP;
    public static final k0 OBJ;
    public static final k0 POLY_OBJ;
    public final char begin;
    public final char end;

    static {
        k0 k0Var = new k0("OBJ", 0, '{', '}');
        OBJ = k0Var;
        k0 k0Var2 = new k0("LIST", 1, '[', ']');
        LIST = k0Var2;
        k0 k0Var3 = new k0("MAP", 2, '{', '}');
        MAP = k0Var3;
        k0 k0Var4 = new k0("POLY_OBJ", 3, '[', ']');
        POLY_OBJ = k0Var4;
        k0[] k0VarArr = {k0Var, k0Var2, k0Var3, k0Var4};
        $VALUES = k0VarArr;
        $ENTRIES = new kotlin.enums.b(k0VarArr);
    }

    public k0(String str, int i, char c, char c2) {
        this.begin = c;
        this.end = c2;
    }

    public static kotlin.enums.a a() {
        return $ENTRIES;
    }

    public static k0 valueOf(String str) {
        return (k0) Enum.valueOf(k0.class, str);
    }

    public static k0[] values() {
        return (k0[]) $VALUES.clone();
    }
}
