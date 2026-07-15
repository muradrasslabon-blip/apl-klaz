package androidx.constraintlayout.compose;

import ebk.data.entities.models.search.SavedSearch;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class p {
    private static final /* synthetic */ p[] $VALUES;
    public static final p BOUNDS;
    public static final p NONE;

    static {
        p pVar = new p(SavedSearch.PUSH_TARGET_NONE, 0);
        NONE = pVar;
        p pVar2 = new p("BOUNDS", 1);
        BOUNDS = pVar2;
        $VALUES = new p[]{pVar, pVar2};
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) $VALUES.clone();
    }
}
