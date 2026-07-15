package ebk.ui.common.compose.advertising;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b LIST = new b("LIST", 0);
    public static final b GRID_SQUARE = new b("GRID_SQUARE", 1);
    public static final b GRID_VERTICAL = new b("GRID_VERTICAL", 2);
    public static final b WIDE = new b("WIDE", 3);

    private static final /* synthetic */ b[] $values() {
        return new b[]{LIST, GRID_SQUARE, GRID_VERTICAL, WIDE};
    }

    static {
        b[] bVarArr$values = $values();
        $VALUES = bVarArr$values;
        $ENTRIES = g0.d(bVarArr$values);
    }

    private b(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}
