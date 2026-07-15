package ebk.ui.post_ad.entities;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ m[] $VALUES;
    public static final m UPGRADE_PACKAGE = new m("UPGRADE_PACKAGE", 0);
    public static final m EDIT_ADS = new m("EDIT_ADS", 1);
    public static final m RE_PARTNER = new m("RE_PARTNER", 2);

    private static final /* synthetic */ m[] $values() {
        return new m[]{UPGRADE_PACKAGE, EDIT_ADS, RE_PARTNER};
    }

    static {
        m[] mVarArr$values = $values();
        $VALUES = mVarArr$values;
        $ENTRIES = g0.d(mVarArr$values);
    }

    private m(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) $VALUES.clone();
    }
}
