package androidx.compose.material;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class o1 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ o1[] $VALUES;
    public static final o1 BottomBar;
    public static final o1 Fab;
    public static final o1 MainContent;
    public static final o1 Snackbar;
    public static final o1 TopBar;

    static {
        o1 o1Var = new o1("TopBar", 0);
        TopBar = o1Var;
        o1 o1Var2 = new o1("MainContent", 1);
        MainContent = o1Var2;
        o1 o1Var3 = new o1("Snackbar", 2);
        Snackbar = o1Var3;
        o1 o1Var4 = new o1("Fab", 3);
        Fab = o1Var4;
        o1 o1Var5 = new o1("BottomBar", 4);
        BottomBar = o1Var5;
        o1[] o1VarArr = {o1Var, o1Var2, o1Var3, o1Var4, o1Var5};
        $VALUES = o1VarArr;
        $ENTRIES = new kotlin.enums.b(o1VarArr);
    }

    public static o1 valueOf(String str) {
        return (o1) Enum.valueOf(o1.class, str);
    }

    public static o1[] values() {
        return (o1[]) $VALUES.clone();
    }
}
