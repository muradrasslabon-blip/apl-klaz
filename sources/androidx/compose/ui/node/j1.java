package androidx.compose.ui.node;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class j1 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ j1[] $VALUES;
    public static final j1 Height;
    public static final j1 Width;

    static {
        j1 j1Var = new j1("Width", 0);
        Width = j1Var;
        j1 j1Var2 = new j1("Height", 1);
        Height = j1Var2;
        j1[] j1VarArr = {j1Var, j1Var2};
        $VALUES = j1VarArr;
        $ENTRIES = new kotlin.enums.b(j1VarArr);
    }

    public static j1 valueOf(String str) {
        return (j1) Enum.valueOf(j1.class, str);
    }

    public static j1[] values() {
        return (j1[]) $VALUES.clone();
    }
}
