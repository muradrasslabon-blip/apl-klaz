package androidx.compose.ui.focus;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ d0[] $VALUES;
    public static final d0 Active;
    public static final d0 ActiveParent;
    public static final d0 Captured;
    public static final d0 Inactive;

    static {
        d0 d0Var = new d0("Active", 0);
        Active = d0Var;
        d0 d0Var2 = new d0("ActiveParent", 1);
        ActiveParent = d0Var2;
        d0 d0Var3 = new d0("Captured", 2);
        Captured = d0Var3;
        d0 d0Var4 = new d0("Inactive", 3);
        Inactive = d0Var4;
        d0[] d0VarArr = {d0Var, d0Var2, d0Var3, d0Var4};
        $VALUES = d0VarArr;
        $ENTRIES = new kotlin.enums.b(d0VarArr);
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) $VALUES.clone();
    }

    public final boolean a() {
        int i = c0.a[ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return true;
        }
        if (i == 4) {
            return false;
        }
        androidx.transition.l0.r();
        return false;
    }

    public final boolean b() {
        int i = c0.a[ordinal()];
        if (i == 1 || i == 2) {
            return true;
        }
        if (i == 3 || i == 4) {
            return false;
        }
        androidx.transition.l0.r();
        return false;
    }
}
