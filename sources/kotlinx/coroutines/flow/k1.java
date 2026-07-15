package kotlinx.coroutines.flow;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k1 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ k1[] $VALUES;
    public static final k1 START;
    public static final k1 STOP;
    public static final k1 STOP_AND_RESET_REPLAY_CACHE;

    static {
        k1 k1Var = new k1("START", 0);
        START = k1Var;
        k1 k1Var2 = new k1("STOP", 1);
        STOP = k1Var2;
        k1 k1Var3 = new k1("STOP_AND_RESET_REPLAY_CACHE", 2);
        STOP_AND_RESET_REPLAY_CACHE = k1Var3;
        k1[] k1VarArr = {k1Var, k1Var2, k1Var3};
        $VALUES = k1VarArr;
        $ENTRIES = new kotlin.enums.b(k1VarArr);
    }

    public static k1 valueOf(String str) {
        return (k1) Enum.valueOf(k1.class, str);
    }

    public static k1[] values() {
        return (k1[]) $VALUES.clone();
    }
}
