package io.ktor.utils.io;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ o0[] $VALUES;
    public static final o0 Default;
    public static final o0 Lenient;

    static {
        o0 o0Var = new o0("Default", 0);
        Default = o0Var;
        o0 o0Var2 = new o0("Lenient", 1);
        Lenient = o0Var2;
        o0[] o0VarArr = {o0Var, o0Var2};
        $VALUES = o0VarArr;
        $ENTRIES = new kotlin.enums.b(o0VarArr);
    }

    public static o0 valueOf(String str) {
        return (o0) Enum.valueOf(o0.class, str);
    }

    public static o0[] values() {
        return (o0[]) $VALUES.clone();
    }
}
