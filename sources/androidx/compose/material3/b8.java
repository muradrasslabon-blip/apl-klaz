package androidx.compose.material3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b8 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b8[] $VALUES;
    public static final b8 BottomBar;
    public static final b8 Fab;
    public static final b8 MainContent;
    public static final b8 Snackbar;
    public static final b8 TopBar;

    static {
        b8 b8Var = new b8("TopBar", 0);
        TopBar = b8Var;
        b8 b8Var2 = new b8("MainContent", 1);
        MainContent = b8Var2;
        b8 b8Var3 = new b8("Snackbar", 2);
        Snackbar = b8Var3;
        b8 b8Var4 = new b8("Fab", 3);
        Fab = b8Var4;
        b8 b8Var5 = new b8("BottomBar", 4);
        BottomBar = b8Var5;
        b8[] b8VarArr = {b8Var, b8Var2, b8Var3, b8Var4, b8Var5};
        $VALUES = b8VarArr;
        $ENTRIES = new kotlin.enums.b(b8VarArr);
    }

    public static b8 valueOf(String str) {
        return (b8) Enum.valueOf(b8.class, str);
    }

    public static b8[] values() {
        return (b8[]) $VALUES.clone();
    }
}
