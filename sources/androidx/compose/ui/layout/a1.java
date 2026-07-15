package androidx.compose.ui.layout;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a1 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ a1[] $VALUES;
    public static final a1 Height;
    public static final a1 Width;

    static {
        a1 a1Var = new a1("Width", 0);
        Width = a1Var;
        a1 a1Var2 = new a1("Height", 1);
        Height = a1Var2;
        a1[] a1VarArr = {a1Var, a1Var2};
        $VALUES = a1VarArr;
        $ENTRIES = new kotlin.enums.b(a1VarArr);
    }

    public static a1 valueOf(String str) {
        return (a1) Enum.valueOf(a1.class, str);
    }

    public static a1[] values() {
        return (a1[]) $VALUES.clone();
    }
}
