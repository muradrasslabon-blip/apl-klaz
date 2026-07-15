package androidx.compose.foundation.text;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class w1 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ w1[] $VALUES;
    public static final w1 Cursor;
    public static final w1 SelectionEnd;
    public static final w1 SelectionStart;

    static {
        w1 w1Var = new w1("Cursor", 0);
        Cursor = w1Var;
        w1 w1Var2 = new w1("SelectionStart", 1);
        SelectionStart = w1Var2;
        w1 w1Var3 = new w1("SelectionEnd", 2);
        SelectionEnd = w1Var3;
        w1[] w1VarArr = {w1Var, w1Var2, w1Var3};
        $VALUES = w1VarArr;
        $ENTRIES = new kotlin.enums.b(w1VarArr);
    }

    public static w1 valueOf(String str) {
        return (w1) Enum.valueOf(w1.class, str);
    }

    public static w1[] values() {
        return (w1[]) $VALUES.clone();
    }
}
