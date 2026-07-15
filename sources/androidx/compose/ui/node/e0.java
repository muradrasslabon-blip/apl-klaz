package androidx.compose.ui.node;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ e0[] $VALUES;
    public static final e0 InLayoutBlock;
    public static final e0 InMeasureBlock;
    public static final e0 NotUsed;

    static {
        e0 e0Var = new e0("InMeasureBlock", 0);
        InMeasureBlock = e0Var;
        e0 e0Var2 = new e0("InLayoutBlock", 1);
        InLayoutBlock = e0Var2;
        e0 e0Var3 = new e0("NotUsed", 2);
        NotUsed = e0Var3;
        e0[] e0VarArr = {e0Var, e0Var2, e0Var3};
        $VALUES = e0VarArr;
        $ENTRIES = new kotlin.enums.b(e0VarArr);
    }

    public static e0 valueOf(String str) {
        return (e0) Enum.valueOf(e0.class, str);
    }

    public static e0[] values() {
        return (e0[]) $VALUES.clone();
    }
}
