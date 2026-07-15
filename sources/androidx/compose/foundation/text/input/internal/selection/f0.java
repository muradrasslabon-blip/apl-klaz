package androidx.compose.foundation.text.input.internal.selection;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ f0[] $VALUES;
    public static final f0 Cursor;
    public static final f0 None;
    public static final f0 Selection;

    static {
        f0 f0Var = new f0("None", 0);
        None = f0Var;
        f0 f0Var2 = new f0("Cursor", 1);
        Cursor = f0Var2;
        f0 f0Var3 = new f0("Selection", 2);
        Selection = f0Var3;
        f0[] f0VarArr = {f0Var, f0Var2, f0Var3};
        $VALUES = f0VarArr;
        $ENTRIES = new kotlin.enums.b(f0VarArr);
    }

    public static f0 valueOf(String str) {
        return (f0) Enum.valueOf(f0.class, str);
    }

    public static f0[] values() {
        return (f0[]) $VALUES.clone();
    }
}
