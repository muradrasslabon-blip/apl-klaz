package androidx.recyclerview.widget;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class z0 {
    private static final /* synthetic */ z0[] $VALUES;
    public static final z0 ALLOW;
    public static final z0 PREVENT;
    public static final z0 PREVENT_WHEN_EMPTY;

    static {
        z0 z0Var = new z0("ALLOW", 0);
        ALLOW = z0Var;
        z0 z0Var2 = new z0("PREVENT_WHEN_EMPTY", 1);
        PREVENT_WHEN_EMPTY = z0Var2;
        z0 z0Var3 = new z0("PREVENT", 2);
        PREVENT = z0Var3;
        $VALUES = new z0[]{z0Var, z0Var2, z0Var3};
    }

    public static z0 valueOf(String str) {
        return (z0) Enum.valueOf(z0.class, str);
    }

    public static z0[] values() {
        return (z0[]) $VALUES.clone();
    }
}
