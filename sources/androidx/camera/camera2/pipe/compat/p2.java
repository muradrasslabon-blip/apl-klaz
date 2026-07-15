package androidx.camera.camera2.pipe.compat;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class p2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ p2[] $VALUES;
    public static final p2 CLOSED;
    public static final p2 CLOSING;
    public static final p2 CREATED;
    public static final p2 CREATING;
    public static final p2 PENDING;

    static {
        p2 p2Var = new p2("PENDING", 0);
        PENDING = p2Var;
        p2 p2Var2 = new p2("CREATING", 1);
        CREATING = p2Var2;
        p2 p2Var3 = new p2("CREATED", 2);
        CREATED = p2Var3;
        p2 p2Var4 = new p2("CLOSING", 3);
        CLOSING = p2Var4;
        p2 p2Var5 = new p2("CLOSED", 4);
        CLOSED = p2Var5;
        p2[] p2VarArr = {p2Var, p2Var2, p2Var3, p2Var4, p2Var5};
        $VALUES = p2VarArr;
        $ENTRIES = new kotlin.enums.b(p2VarArr);
    }

    public static p2 valueOf(String str) {
        return (p2) Enum.valueOf(p2.class, str);
    }

    public static p2[] values() {
        return (p2[]) $VALUES.clone();
    }
}
