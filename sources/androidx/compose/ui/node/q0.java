package androidx.compose.ui.node;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class q0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ q0[] $VALUES;
    public static final q0 IsNotPlaced;
    public static final q0 IsPlacedInApproach;
    public static final q0 IsPlacedInLookahead;

    static {
        q0 q0Var = new q0("IsPlacedInLookahead", 0);
        IsPlacedInLookahead = q0Var;
        q0 q0Var2 = new q0("IsPlacedInApproach", 1);
        IsPlacedInApproach = q0Var2;
        q0 q0Var3 = new q0("IsNotPlaced", 2);
        IsNotPlaced = q0Var3;
        q0[] q0VarArr = {q0Var, q0Var2, q0Var3};
        $VALUES = q0VarArr;
        $ENTRIES = new kotlin.enums.b(q0VarArr);
    }

    public static q0 valueOf(String str) {
        return (q0) Enum.valueOf(q0.class, str);
    }

    public static q0[] values() {
        return (q0[]) $VALUES.clone();
    }
}
