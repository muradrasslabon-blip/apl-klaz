package androidx.compose.foundation.text.input.internal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b2[] $VALUES;
    public static final b2 End;
    public static final b2 Start;

    static {
        b2 b2Var = new b2("Start", 0);
        Start = b2Var;
        b2 b2Var2 = new b2("End", 1);
        End = b2Var2;
        b2[] b2VarArr = {b2Var, b2Var2};
        $VALUES = b2VarArr;
        $ENTRIES = new kotlin.enums.b(b2VarArr);
    }

    public static b2 valueOf(String str) {
        return (b2) Enum.valueOf(b2.class, str);
    }

    public static b2[] values() {
        return (b2[]) $VALUES.clone();
    }
}
