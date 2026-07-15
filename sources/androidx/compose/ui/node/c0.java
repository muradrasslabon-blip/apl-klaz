package androidx.compose.ui.node;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ c0[] $VALUES;
    public static final c0 Idle;
    public static final c0 LayingOut;
    public static final c0 LookaheadLayingOut;
    public static final c0 LookaheadMeasuring;
    public static final c0 Measuring;

    static {
        c0 c0Var = new c0("Measuring", 0);
        Measuring = c0Var;
        c0 c0Var2 = new c0("LookaheadMeasuring", 1);
        LookaheadMeasuring = c0Var2;
        c0 c0Var3 = new c0("LayingOut", 2);
        LayingOut = c0Var3;
        c0 c0Var4 = new c0("LookaheadLayingOut", 3);
        LookaheadLayingOut = c0Var4;
        c0 c0Var5 = new c0("Idle", 4);
        Idle = c0Var5;
        c0[] c0VarArr = {c0Var, c0Var2, c0Var3, c0Var4, c0Var5};
        $VALUES = c0VarArr;
        $ENTRIES = new kotlin.enums.b(c0VarArr);
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) $VALUES.clone();
    }
}
