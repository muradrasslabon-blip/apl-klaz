package androidx.constraintlayout.core.widgets.analyzer;

import ebk.data.entities.models.search.SavedSearch;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class t {
    private static final /* synthetic */ t[] $VALUES;
    public static final t CENTER;
    public static final t END;
    public static final t NONE;
    public static final t START;

    static {
        t tVar = new t(SavedSearch.PUSH_TARGET_NONE, 0);
        NONE = tVar;
        t tVar2 = new t("START", 1);
        START = tVar2;
        t tVar3 = new t("END", 2);
        END = tVar3;
        t tVar4 = new t("CENTER", 3);
        CENTER = tVar4;
        $VALUES = new t[]{tVar, tVar2, tVar3, tVar4};
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) $VALUES.clone();
    }
}
