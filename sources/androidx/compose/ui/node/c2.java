package androidx.compose.ui.node;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ c2[] $VALUES;
    public static final c2 CancelTraversal;
    public static final c2 ContinueTraversal;
    public static final c2 SkipSubtreeAndContinueTraversal;

    static {
        c2 c2Var = new c2("ContinueTraversal", 0);
        ContinueTraversal = c2Var;
        c2 c2Var2 = new c2("SkipSubtreeAndContinueTraversal", 1);
        SkipSubtreeAndContinueTraversal = c2Var2;
        c2 c2Var3 = new c2("CancelTraversal", 2);
        CancelTraversal = c2Var3;
        c2[] c2VarArr = {c2Var, c2Var2, c2Var3};
        $VALUES = c2VarArr;
        $ENTRIES = new kotlin.enums.b(c2VarArr);
    }

    public static c2 valueOf(String str) {
        return (c2) Enum.valueOf(c2.class, str);
    }

    public static c2[] values() {
        return (c2[]) $VALUES.clone();
    }
}
