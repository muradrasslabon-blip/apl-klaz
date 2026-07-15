package ebk.ui.developer_options.main;

import com.ebay.kleinanzeigen.R;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    private final int textRes;
    public static final a BACKEND_SETTINGS = new a("BACKEND_SETTINGS", 0, R.string.ka_dev_options_backend);
    public static final a FEATURE_FLAGS = new a("FEATURE_FLAGS", 1, R.string.ka_dev_options_configs);
    public static final a DATA_STORE = new a("DATA_STORE", 2, R.string.ka_dev_options_data_store);
    public static final a TWEAKS = new a("TWEAKS", 3, R.string.ka_dev_options_tweaks);
    public static final a TRACKING = new a("TRACKING", 4, R.string.ka_dev_options_tracking);
    public static final a ADVERTISING_OPTIONS = new a("ADVERTISING_OPTIONS", 5, R.string.ka_dev_options_advertising_options);
    public static final a GDPR = new a("GDPR", 6, R.string.ka_dev_options_gdpr);
    public static final a SHARED_PREFERENCES = new a("SHARED_PREFERENCES", 7, R.string.ka_dev_options_shared_prefs);
    public static final a DESIGN_SYSTEM = new a("DESIGN_SYSTEM", 8, R.string.dev_options_design_system);
    public static final a DESIGN_SYSTEM_LEGACY = new a("DESIGN_SYSTEM_LEGACY", 9, R.string.ka_dev_options_design_system_legacy);
    public static final a SHORTCUTS = new a("SHORTCUTS", 10, R.string.ka_dev_options_shortcuts);

    private static final /* synthetic */ a[] $values() {
        return new a[]{BACKEND_SETTINGS, FEATURE_FLAGS, DATA_STORE, TWEAKS, TRACKING, ADVERTISING_OPTIONS, GDPR, SHARED_PREFERENCES, DESIGN_SYSTEM, DESIGN_SYSTEM_LEGACY, SHORTCUTS};
    }

    static {
        a[] aVarArr$values = $values();
        $VALUES = aVarArr$values;
        $ENTRIES = g0.d(aVarArr$values);
    }

    private a(String str, int i, int i2) {
        this.textRes = i2;
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    public final int getTextRes() {
        return this.textRes;
    }
}
