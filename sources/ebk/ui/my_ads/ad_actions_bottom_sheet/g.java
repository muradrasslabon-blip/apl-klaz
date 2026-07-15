package ebk.ui.my_ads.ad_actions_bottom_sheet;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    public static final g EDIT = new g("EDIT", 0);
    public static final g SHARE = new g("SHARE", 1);
    public static final g EXTEND = new g("EXTEND", 2);
    public static final g ADD_TO_SHOWCASE = new g("ADD_TO_SHOWCASE", 3);
    public static final g REMOVE_FROM_SHOWCASE = new g("REMOVE_FROM_SHOWCASE", 4);
    public static final g REMOVE_FROM_CONT_TOP_AD = new g("REMOVE_FROM_CONT_TOP_AD", 5);
    public static final g REMOVE_FROM_CONT_HIGHLIGHTS = new g("REMOVE_FROM_CONT_HIGHLIGHTS", 6);
    public static final g REMOVE_FROM_CONT_PRIO_AD = new g("REMOVE_FROM_CONT_PRIO_AD", 7);
    public static final g DELETE = new g("DELETE", 8);
    public static final g AVAILABILITY_RADIUS = new g("AVAILABILITY_RADIUS", 9);
    public static final g AD_DUPLICATION = new g("AD_DUPLICATION", 10);
    public static final g UNKNOWN = new g("UNKNOWN", 11);

    private static final /* synthetic */ g[] $values() {
        return new g[]{EDIT, SHARE, EXTEND, ADD_TO_SHOWCASE, REMOVE_FROM_SHOWCASE, REMOVE_FROM_CONT_TOP_AD, REMOVE_FROM_CONT_HIGHLIGHTS, REMOVE_FROM_CONT_PRIO_AD, DELETE, AVAILABILITY_RADIUS, AD_DUPLICATION, UNKNOWN};
    }

    static {
        g[] gVarArr$values = $values();
        $VALUES = gVarArr$values;
        $ENTRIES = g0.d(gVarArr$values);
    }

    private g(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }
}
