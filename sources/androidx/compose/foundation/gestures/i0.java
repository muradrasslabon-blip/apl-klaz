package androidx.compose.foundation.gestures;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ i0[] $VALUES;
    public static final i0 No;
    public static final i0 NotInitialized;
    public static final i0 Yes;

    static {
        i0 i0Var = new i0("Yes", 0);
        Yes = i0Var;
        i0 i0Var2 = new i0("No", 1);
        No = i0Var2;
        i0 i0Var3 = new i0("NotInitialized", 2);
        NotInitialized = i0Var3;
        i0[] i0VarArr = {i0Var, i0Var2, i0Var3};
        $VALUES = i0VarArr;
        $ENTRIES = new kotlin.enums.b(i0VarArr);
    }

    public static i0 valueOf(String str) {
        return (i0) Enum.valueOf(i0.class, str);
    }

    public static i0[] values() {
        return (i0[]) $VALUES.clone();
    }
}
