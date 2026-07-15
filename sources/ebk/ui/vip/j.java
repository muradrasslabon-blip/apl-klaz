package ebk.ui.vip;

import ebk.data.entities.models.search.SavedSearch;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ j[] $VALUES;
    public static final j VIP_GALLERY = new j("VIP_GALLERY", 0);
    public static final j VIP_PARTNERSHIPS = new j("VIP_PARTNERSHIPS", 1);
    public static final j VIP_BELLY = new j("VIP_BELLY", 2);
    public static final j VIP_SIMILAR_ITEMS = new j("VIP_SIMILAR_ITEMS", 3);
    public static final j VIP_STICKY_FULLSCREEN_GALLERY = new j("VIP_STICKY_FULLSCREEN_GALLERY", 4);
    public static final j VIP_FULLSCREEN_GALLERY = new j("VIP_FULLSCREEN_GALLERY", 5);
    public static final j NONE = new j(SavedSearch.PUSH_TARGET_NONE, 6);

    private static final /* synthetic */ j[] $values() {
        return new j[]{VIP_GALLERY, VIP_PARTNERSHIPS, VIP_BELLY, VIP_SIMILAR_ITEMS, VIP_STICKY_FULLSCREEN_GALLERY, VIP_FULLSCREEN_GALLERY, NONE};
    }

    static {
        j[] jVarArr$values = $values();
        $VALUES = jVarArr$values;
        $ENTRIES = g0.d(jVarArr$values);
    }

    private j(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }
}
