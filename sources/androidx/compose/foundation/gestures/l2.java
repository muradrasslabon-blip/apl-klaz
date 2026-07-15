package androidx.compose.foundation.gestures;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class l2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ l2[] $VALUES;
    public static final l2 Horizontal;
    public static final l2 Vertical;

    static {
        l2 l2Var = new l2("Vertical", 0);
        Vertical = l2Var;
        l2 l2Var2 = new l2("Horizontal", 1);
        Horizontal = l2Var2;
        l2[] l2VarArr = {l2Var, l2Var2};
        $VALUES = l2VarArr;
        $ENTRIES = new kotlin.enums.b(l2VarArr);
    }

    public static l2 valueOf(String str) {
        return (l2) Enum.valueOf(l2.class, str);
    }

    public static l2[] values() {
        return (l2[]) $VALUES.clone();
    }
}
