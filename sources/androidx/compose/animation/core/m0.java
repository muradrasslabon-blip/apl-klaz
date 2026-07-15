package androidx.compose.animation.core;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ m0[] $VALUES;
    public static final m0 Default;
    public static final m0 PreventUserInput;
    public static final m0 UserInput;

    static {
        m0 m0Var = new m0("Default", 0);
        Default = m0Var;
        m0 m0Var2 = new m0("UserInput", 1);
        UserInput = m0Var2;
        m0 m0Var3 = new m0("PreventUserInput", 2);
        PreventUserInput = m0Var3;
        m0[] m0VarArr = {m0Var, m0Var2, m0Var3};
        $VALUES = m0VarArr;
        $ENTRIES = new kotlin.enums.b(m0VarArr);
    }

    public static m0 valueOf(String str) {
        return (m0) Enum.valueOf(m0.class, str);
    }

    public static m0[] values() {
        return (m0[]) $VALUES.clone();
    }
}
