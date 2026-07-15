package ebk.ui.post_ad.entities;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    public static final g DOCUMENT = new g("DOCUMENT", 0, "");
    public static final g VIDEO = new g("VIDEO", 1, "application/x-ebayk-youtube-id");
    public static final g VIRTUAL_TOUR = new g("VIRTUAL_TOUR", 2, "application/360-virtual-tour");
    private final String typeString;

    private static final /* synthetic */ g[] $values() {
        return new g[]{DOCUMENT, VIDEO, VIRTUAL_TOUR};
    }

    static {
        g[] gVarArr$values = $values();
        $VALUES = gVarArr$values;
        $ENTRIES = g0.d(gVarArr$values);
    }

    private g(String str, int i, String str2) {
        this.typeString = str2;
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

    public final String getTypeString() {
        return this.typeString;
    }
}
