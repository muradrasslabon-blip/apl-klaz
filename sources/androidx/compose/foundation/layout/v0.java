package androidx.compose.foundation.layout;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class v0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ v0[] $VALUES;
    public static final v0 Clip;
    public static final v0 ExpandIndicator;
    public static final v0 ExpandOrCollapseIndicator;
    public static final v0 Visible;

    static {
        v0 v0Var = new v0("Visible", 0);
        Visible = v0Var;
        v0 v0Var2 = new v0("Clip", 1);
        Clip = v0Var2;
        v0 v0Var3 = new v0("ExpandIndicator", 2);
        ExpandIndicator = v0Var3;
        v0 v0Var4 = new v0("ExpandOrCollapseIndicator", 3);
        ExpandOrCollapseIndicator = v0Var4;
        v0[] v0VarArr = {v0Var, v0Var2, v0Var3, v0Var4};
        $VALUES = v0VarArr;
        $ENTRIES = new kotlin.enums.b(v0VarArr);
    }

    public static v0 valueOf(String str) {
        return (v0) Enum.valueOf(v0.class, str);
    }

    public static v0[] values() {
        return (v0[]) $VALUES.clone();
    }
}
