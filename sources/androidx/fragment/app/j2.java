package androidx.fragment.app;

import ebk.data.entities.models.search.SavedSearch;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class j2 {
    private static final /* synthetic */ j2[] $VALUES;
    public static final j2 ADDING;
    public static final j2 NONE;
    public static final j2 REMOVING;

    static {
        j2 j2Var = new j2(SavedSearch.PUSH_TARGET_NONE, 0);
        NONE = j2Var;
        j2 j2Var2 = new j2("ADDING", 1);
        ADDING = j2Var2;
        j2 j2Var3 = new j2("REMOVING", 2);
        REMOVING = j2Var3;
        $VALUES = new j2[]{j2Var, j2Var2, j2Var3};
    }

    public static j2 valueOf(String str) {
        return (j2) Enum.valueOf(j2.class, str);
    }

    public static j2[] values() {
        return (j2[]) $VALUES.clone();
    }
}
