package androidx.camera.camera2.pipe.compat;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b4 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b4[] $VALUES;
    public static final b4 CREATED;
    public static final b4 CREATING;
    public static final b4 PENDING;

    static {
        b4 b4Var = new b4("PENDING", 0);
        PENDING = b4Var;
        b4 b4Var2 = new b4("CREATING", 1);
        CREATING = b4Var2;
        b4 b4Var3 = new b4("CREATED", 2);
        CREATED = b4Var3;
        b4[] b4VarArr = {b4Var, b4Var2, b4Var3};
        $VALUES = b4VarArr;
        $ENTRIES = new kotlin.enums.b(b4VarArr);
    }

    public static b4 valueOf(String str) {
        return (b4) Enum.valueOf(b4.class, str);
    }

    public static b4[] values() {
        return (b4[]) $VALUES.clone();
    }
}
