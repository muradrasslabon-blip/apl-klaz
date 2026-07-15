package androidx.compose.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class k1 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ k1[] $VALUES;
    public static final k1 Applied;
    public static final k1 ApplyPending;
    public static final k1 Cancelled;
    public static final k1 InitialPending;
    public static final k1 Invalid;
    public static final k1 RecomposePending;
    public static final k1 Recomposing;

    static {
        k1 k1Var = new k1("Invalid", 0);
        Invalid = k1Var;
        k1 k1Var2 = new k1("Cancelled", 1);
        Cancelled = k1Var2;
        k1 k1Var3 = new k1("InitialPending", 2);
        InitialPending = k1Var3;
        k1 k1Var4 = new k1("RecomposePending", 3);
        RecomposePending = k1Var4;
        k1 k1Var5 = new k1("Recomposing", 4);
        Recomposing = k1Var5;
        k1 k1Var6 = new k1("ApplyPending", 5);
        ApplyPending = k1Var6;
        k1 k1Var7 = new k1("Applied", 6);
        Applied = k1Var7;
        k1[] k1VarArr = {k1Var, k1Var2, k1Var3, k1Var4, k1Var5, k1Var6, k1Var7};
        $VALUES = k1VarArr;
        $ENTRIES = new kotlin.enums.b(k1VarArr);
    }

    public static k1 valueOf(String str) {
        return (k1) Enum.valueOf(k1.class, str);
    }

    public static k1[] values() {
        return (k1[]) $VALUES.clone();
    }
}
