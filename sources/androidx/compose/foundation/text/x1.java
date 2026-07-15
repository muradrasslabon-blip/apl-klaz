package androidx.compose.foundation.text;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class x1 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ x1[] $VALUES;
    public static final x1 Cursor;
    public static final x1 None;
    public static final x1 Selection;

    static {
        x1 x1Var = new x1("None", 0);
        None = x1Var;
        x1 x1Var2 = new x1("Selection", 1);
        Selection = x1Var2;
        x1 x1Var3 = new x1("Cursor", 2);
        Cursor = x1Var3;
        x1[] x1VarArr = {x1Var, x1Var2, x1Var3};
        $VALUES = x1VarArr;
        $ENTRIES = new kotlin.enums.b(x1VarArr);
    }

    public static x1 valueOf(String str) {
        return (x1) Enum.valueOf(x1.class, str);
    }

    public static x1[] values() {
        return (x1[]) $VALUES.clone();
    }
}
