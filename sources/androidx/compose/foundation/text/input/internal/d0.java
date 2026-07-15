package androidx.compose.foundation.text.input.internal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ d0[] $VALUES;
    public static final d0 Deletion;
    public static final d0 Insertion;
    public static final d0 Replacement;
    public static final d0 Untransformed;

    static {
        d0 d0Var = new d0("Untransformed", 0);
        Untransformed = d0Var;
        d0 d0Var2 = new d0("Insertion", 1);
        Insertion = d0Var2;
        d0 d0Var3 = new d0("Replacement", 2);
        Replacement = d0Var3;
        d0 d0Var4 = new d0("Deletion", 3);
        Deletion = d0Var4;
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
}
