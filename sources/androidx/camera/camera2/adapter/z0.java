package androidx.camera.camera2.adapter;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class z0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ z0[] $VALUES;
    public static final z0 WITHOUT_FEATURE_COMBO;
    public static final z0 WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT;
    public static final z0 WITH_FEATURE_COMBO;

    static {
        z0 z0Var = new z0("WITHOUT_FEATURE_COMBO", 0);
        WITHOUT_FEATURE_COMBO = z0Var;
        z0 z0Var2 = new z0("WITH_FEATURE_COMBO", 1);
        WITH_FEATURE_COMBO = z0Var2;
        z0 z0Var3 = new z0("WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT", 2);
        WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT = z0Var3;
        z0[] z0VarArr = {z0Var, z0Var2, z0Var3};
        $VALUES = z0VarArr;
        $ENTRIES = new kotlin.enums.b(z0VarArr);
    }

    public static z0 valueOf(String str) {
        return (z0) Enum.valueOf(z0.class, str);
    }

    public static z0[] values() {
        return (z0[]) $VALUES.clone();
    }
}
