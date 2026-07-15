package androidx.compose.ui.platform;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class q2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ q2[] $VALUES;
    public static final q2 Hidden;
    public static final q2 Shown;

    static {
        q2 q2Var = new q2("Shown", 0);
        Shown = q2Var;
        q2 q2Var2 = new q2("Hidden", 1);
        Hidden = q2Var2;
        q2[] q2VarArr = {q2Var, q2Var2};
        $VALUES = q2VarArr;
        $ENTRIES = new kotlin.enums.b(q2VarArr);
    }

    public static q2 valueOf(String str) {
        return (q2) Enum.valueOf(q2.class, str);
    }

    public static q2[] values() {
        return (q2[]) $VALUES.clone();
    }
}
