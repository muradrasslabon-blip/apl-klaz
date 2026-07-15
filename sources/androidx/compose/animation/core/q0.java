package androidx.compose.animation.core;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class q0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ q0[] $VALUES;
    public static final q0 Restart;
    public static final q0 Reverse;

    static {
        q0 q0Var = new q0("Restart", 0);
        Restart = q0Var;
        q0 q0Var2 = new q0("Reverse", 1);
        Reverse = q0Var2;
        q0[] q0VarArr = {q0Var, q0Var2};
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
