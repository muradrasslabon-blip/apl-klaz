package androidx.camera.core.impl;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class p2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ p2[] $VALUES;
    public static final p2 CAPTURE_SESSION_TABLES;
    public static final p2 FEATURE_COMBINATION_TABLE;

    static {
        p2 p2Var = new p2("FEATURE_COMBINATION_TABLE", 0);
        FEATURE_COMBINATION_TABLE = p2Var;
        p2 p2Var2 = new p2("CAPTURE_SESSION_TABLES", 1);
        CAPTURE_SESSION_TABLES = p2Var2;
        p2[] p2VarArr = {p2Var, p2Var2};
        $VALUES = p2VarArr;
        $ENTRIES = new kotlin.enums.b(p2VarArr);
    }

    public static p2 valueOf(String str) {
        return (p2) Enum.valueOf(p2.class, str);
    }

    public static p2[] values() {
        return (p2[]) $VALUES.clone();
    }
}
