package ebk.ui.home.state;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    public static final e GRID_VERTICAL = new e("GRID_VERTICAL", 0);
    public static final e GRID_SQUARE = new e("GRID_SQUARE", 1);
    public static final e WIDE_FULL_WIDTH = new e("WIDE_FULL_WIDTH", 2);

    private static final /* synthetic */ e[] $values() {
        return new e[]{GRID_VERTICAL, GRID_SQUARE, WIDE_FULL_WIDTH};
    }

    static {
        e[] eVarArr$values = $values();
        $VALUES = eVarArr$values;
        $ENTRIES = g0.d(eVarArr$values);
    }

    private e(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
