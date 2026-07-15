package androidx.compose.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class s1 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ s1[] $VALUES;
    public static final s1 Idle;
    public static final s1 Inactive;
    public static final s1 InactivePendingWork;
    public static final s1 PendingWork;
    public static final s1 ShutDown;
    public static final s1 ShuttingDown;

    static {
        s1 s1Var = new s1("ShutDown", 0);
        ShutDown = s1Var;
        s1 s1Var2 = new s1("ShuttingDown", 1);
        ShuttingDown = s1Var2;
        s1 s1Var3 = new s1("Inactive", 2);
        Inactive = s1Var3;
        s1 s1Var4 = new s1("InactivePendingWork", 3);
        InactivePendingWork = s1Var4;
        s1 s1Var5 = new s1("Idle", 4);
        Idle = s1Var5;
        s1 s1Var6 = new s1("PendingWork", 5);
        PendingWork = s1Var6;
        s1[] s1VarArr = {s1Var, s1Var2, s1Var3, s1Var4, s1Var5, s1Var6};
        $VALUES = s1VarArr;
        $ENTRIES = new kotlin.enums.b(s1VarArr);
    }

    public static s1 valueOf(String str) {
        return (s1) Enum.valueOf(s1.class, str);
    }

    public static s1[] values() {
        return (s1[]) $VALUES.clone();
    }
}
