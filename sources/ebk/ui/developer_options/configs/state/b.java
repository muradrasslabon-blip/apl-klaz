package ebk.ui.developer_options.configs.state;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b ALL = new b("ALL", 0);
    public static final b AB_TESTS = new b("AB_TESTS", 1);
    public static final b FEATURE_FLAGS = new b("FEATURE_FLAGS", 2);
    public static final b REMOTE_CONFIGS = new b("REMOTE_CONFIGS", 3);

    private static final /* synthetic */ b[] $values() {
        return new b[]{ALL, AB_TESTS, FEATURE_FLAGS, REMOTE_CONFIGS};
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
