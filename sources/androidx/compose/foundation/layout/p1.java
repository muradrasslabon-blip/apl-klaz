package androidx.compose.foundation.layout;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class p1 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ p1[] $VALUES;
    public static final p1 Max;
    public static final p1 Min;

    static {
        p1 p1Var = new p1("Min", 0);
        Min = p1Var;
        p1 p1Var2 = new p1("Max", 1);
        Max = p1Var2;
        p1[] p1VarArr = {p1Var, p1Var2};
        $VALUES = p1VarArr;
        $ENTRIES = new kotlin.enums.b(p1VarArr);
    }

    public static p1 valueOf(String str) {
        return (p1) Enum.valueOf(p1.class, str);
    }

    public static p1[] values() {
        return (p1[]) $VALUES.clone();
    }
}
