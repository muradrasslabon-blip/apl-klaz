package androidx.compose.material3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c9 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ c9[] $VALUES;
    public static final c9 THUMB;
    public static final c9 TRACK;

    static {
        c9 c9Var = new c9("THUMB", 0);
        THUMB = c9Var;
        c9 c9Var2 = new c9("TRACK", 1);
        TRACK = c9Var2;
        c9[] c9VarArr = {c9Var, c9Var2};
        $VALUES = c9VarArr;
        $ENTRIES = new kotlin.enums.b(c9VarArr);
    }

    public static c9 valueOf(String str) {
        return (c9) Enum.valueOf(c9.class, str);
    }

    public static c9[] values() {
        return (c9[]) $VALUES.clone();
    }
}
