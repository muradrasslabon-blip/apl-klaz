package ebk.ui.msgbox.user_rating.bottom_sheet;

import ebk.data.entities.models.search.SavedSearch;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ i[] $VALUES;
    public static final i NONE = new i(SavedSearch.PUSH_TARGET_NONE, 0);
    public static final i SUCCESS = new i("SUCCESS", 1);
    public static final i FAILURE = new i("FAILURE", 2);

    private static final /* synthetic */ i[] $values() {
        return new i[]{NONE, SUCCESS, FAILURE};
    }

    static {
        i[] iVarArr$values = $values();
        $VALUES = iVarArr$values;
        $ENTRIES = g0.d(iVarArr$values);
    }

    private i(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) $VALUES.clone();
    }
}
