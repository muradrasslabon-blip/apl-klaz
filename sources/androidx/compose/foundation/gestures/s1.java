package androidx.compose.foundation.gestures;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class s1 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ s1[] $VALUES;
    public static final s1 No;
    public static final s1 NotInitialized;
    public static final s1 Yes;

    static {
        s1 s1Var = new s1("Yes", 0);
        Yes = s1Var;
        s1 s1Var2 = new s1("No", 1);
        No = s1Var2;
        s1 s1Var3 = new s1("NotInitialized", 2);
        NotInitialized = s1Var3;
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
