package androidx.compose.animation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class p0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ p0[] $VALUES;
    public static final p0 PostExit;
    public static final p0 PreEnter;
    public static final p0 Visible;

    static {
        p0 p0Var = new p0("PreEnter", 0);
        PreEnter = p0Var;
        p0 p0Var2 = new p0("Visible", 1);
        Visible = p0Var2;
        p0 p0Var3 = new p0("PostExit", 2);
        PostExit = p0Var3;
        p0[] p0VarArr = {p0Var, p0Var2, p0Var3};
        $VALUES = p0VarArr;
        $ENTRIES = new kotlin.enums.b(p0VarArr);
    }

    public static p0 valueOf(String str) {
        return (p0) Enum.valueOf(p0.class, str);
    }

    public static p0[] values() {
        return (p0[]) $VALUES.clone();
    }
}
