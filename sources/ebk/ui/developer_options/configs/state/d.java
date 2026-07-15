package ebk.ui.developer_options.configs.state;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final d KAMELEOON = new d("KAMELEOON", 0);
    public static final d MINILABS = new d("MINILABS", 1);
    public static final d REMOTE_FEATURE_FLAG = new d("REMOTE_FEATURE_FLAG", 2);
    public static final d LEGACY_REMOTE_CONFIG = new d("LEGACY_REMOTE_CONFIG", 3);
    public static final d LEGACY_LIBERTY_REMOTE_CONFIG = new d("LEGACY_LIBERTY_REMOTE_CONFIG", 4);

    private static final /* synthetic */ d[] $values() {
        return new d[]{KAMELEOON, MINILABS, REMOTE_FEATURE_FLAG, LEGACY_REMOTE_CONFIG, LEGACY_LIBERTY_REMOTE_CONFIG};
    }

    static {
        d[] dVarArr$values = $values();
        $VALUES = dVarArr$values;
        $ENTRIES = g0.d(dVarArr$values);
    }

    private d(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }
}
