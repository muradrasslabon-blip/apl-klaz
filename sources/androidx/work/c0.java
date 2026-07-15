package androidx.work;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ c0[] $VALUES;
    public static final c0 BLOCKED;
    public static final c0 CANCELLED;
    public static final c0 ENQUEUED;
    public static final c0 FAILED;
    public static final c0 RUNNING;
    public static final c0 SUCCEEDED;

    static {
        c0 c0Var = new c0("ENQUEUED", 0);
        ENQUEUED = c0Var;
        c0 c0Var2 = new c0("RUNNING", 1);
        RUNNING = c0Var2;
        c0 c0Var3 = new c0("SUCCEEDED", 2);
        SUCCEEDED = c0Var3;
        c0 c0Var4 = new c0("FAILED", 3);
        FAILED = c0Var4;
        c0 c0Var5 = new c0("BLOCKED", 4);
        BLOCKED = c0Var5;
        c0 c0Var6 = new c0("CANCELLED", 5);
        CANCELLED = c0Var6;
        c0[] c0VarArr = {c0Var, c0Var2, c0Var3, c0Var4, c0Var5, c0Var6};
        $VALUES = c0VarArr;
        $ENTRIES = new kotlin.enums.b(c0VarArr);
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) $VALUES.clone();
    }

    public final boolean a() {
        return this == SUCCEEDED || this == FAILED || this == CANCELLED;
    }
}
