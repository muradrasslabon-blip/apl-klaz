package kotlinx.datetime.format;

import ebk.data.entities.models.search.SavedSearch;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class z0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ z0[] $VALUES;
    public static final z0 NONE;
    public static final z0 SPACE;
    public static final z0 ZERO;

    static {
        z0 z0Var = new z0(SavedSearch.PUSH_TARGET_NONE, 0);
        NONE = z0Var;
        z0 z0Var2 = new z0("ZERO", 1);
        ZERO = z0Var2;
        z0 z0Var3 = new z0("SPACE", 2);
        SPACE = z0Var3;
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
