package ebk.ui.common.compose.advertising;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final c LIST = new c("LIST", 0);
    public static final c GRID_SQUARE = new c("GRID_SQUARE", 1);
    public static final c GRID_VERTICAL = new c("GRID_VERTICAL", 2);
    public static final c WIDE = new c("WIDE", 3);
    public static final c COLLECTION_AD = new c("COLLECTION_AD", 4);
    public static final c CATTO = new c("CATTO", 5);

    private static final /* synthetic */ c[] $values() {
        return new c[]{LIST, GRID_SQUARE, GRID_VERTICAL, WIDE, COLLECTION_AD, CATTO};
    }

    static {
        c[] cVarArr$values = $values();
        $VALUES = cVarArr$values;
        $ENTRIES = g0.d(cVarArr$values);
    }

    private c(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }
}
