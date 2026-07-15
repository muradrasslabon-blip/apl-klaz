package androidx.compose.material3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class y8 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ y8[] $VALUES;
    public static final y8 Expanded;
    public static final y8 Hidden;
    public static final y8 PartiallyExpanded;

    static {
        y8 y8Var = new y8("Hidden", 0);
        Hidden = y8Var;
        y8 y8Var2 = new y8("Expanded", 1);
        Expanded = y8Var2;
        y8 y8Var3 = new y8("PartiallyExpanded", 2);
        PartiallyExpanded = y8Var3;
        y8[] y8VarArr = {y8Var, y8Var2, y8Var3};
        $VALUES = y8VarArr;
        $ENTRIES = new kotlin.enums.b(y8VarArr);
    }

    public static y8 valueOf(String str) {
        return (y8) Enum.valueOf(y8.class, str);
    }

    public static y8[] values() {
        return (y8[]) $VALUES.clone();
    }
}
