package ebk.design.compose.components.slider;

import ebk.data.entities.models.search.SavedSearch;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ p[] $VALUES;
    public static final p NONE = new p(SavedSearch.PUSH_TARGET_NONE, 0);
    public static final p START_THUMB = new p("START_THUMB", 1);
    public static final p END_THUMB = new p("END_THUMB", 2);

    private static final /* synthetic */ p[] $values() {
        return new p[]{NONE, START_THUMB, END_THUMB};
    }

    static {
        p[] pVarArr$values = $values();
        $VALUES = pVarArr$values;
        $ENTRIES = g0.d(pVarArr$values);
    }

    private p(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) $VALUES.clone();
    }
}
