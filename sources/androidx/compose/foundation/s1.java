package androidx.compose.foundation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class s1 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ s1[] $VALUES;
    public static final s1 Default;
    public static final s1 PreventUserInput;
    public static final s1 UserInput;

    static {
        s1 s1Var = new s1("Default", 0);
        Default = s1Var;
        s1 s1Var2 = new s1("UserInput", 1);
        UserInput = s1Var2;
        s1 s1Var3 = new s1("PreventUserInput", 2);
        PreventUserInput = s1Var3;
        s1[] s1VarArr = {s1Var, s1Var2, s1Var3};
        $VALUES = s1VarArr;
        $ENTRIES = new kotlin.enums.b(s1VarArr);
    }

    public static s1 valueOf(String str) {
        return (s1) Enum.valueOf(s1.class, str);
    }

    public static s1[] values() {
        return (s1[]) $VALUES.clone();
    }
}
