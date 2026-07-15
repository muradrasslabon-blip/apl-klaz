package androidx.compose.foundation.layout;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class k0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ k0[] $VALUES;
    public static final k0 Both;
    public static final k0 Horizontal;
    public static final k0 Vertical;

    static {
        k0 k0Var = new k0("Vertical", 0);
        Vertical = k0Var;
        k0 k0Var2 = new k0("Horizontal", 1);
        Horizontal = k0Var2;
        k0 k0Var3 = new k0("Both", 2);
        Both = k0Var3;
        k0[] k0VarArr = {k0Var, k0Var2, k0Var3};
        $VALUES = k0VarArr;
        $ENTRIES = new kotlin.enums.b(k0VarArr);
    }

    public static k0 valueOf(String str) {
        return (k0) Enum.valueOf(k0.class, str);
    }

    public static k0[] values() {
        return (k0[]) $VALUES.clone();
    }
}
