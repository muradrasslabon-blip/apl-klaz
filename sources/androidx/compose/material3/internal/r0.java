package androidx.compose.material3.internal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class r0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ r0[] $VALUES;
    public static final r0 Focused;
    public static final r0 UnfocusedEmpty;
    public static final r0 UnfocusedNotEmpty;

    static {
        r0 r0Var = new r0("Focused", 0);
        Focused = r0Var;
        r0 r0Var2 = new r0("UnfocusedEmpty", 1);
        UnfocusedEmpty = r0Var2;
        r0 r0Var3 = new r0("UnfocusedNotEmpty", 2);
        UnfocusedNotEmpty = r0Var3;
        r0[] r0VarArr = {r0Var, r0Var2, r0Var3};
        $VALUES = r0VarArr;
        $ENTRIES = new kotlin.enums.b(r0VarArr);
    }

    public static r0 valueOf(String str) {
        return (r0) Enum.valueOf(r0.class, str);
    }

    public static r0[] values() {
        return (r0[]) $VALUES.clone();
    }
}
