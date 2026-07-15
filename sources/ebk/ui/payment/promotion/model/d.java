package ebk.ui.payment.promotion.model;

import com.ebay.kleinanzeigen.R;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final c Companion;
    private final int backgroundColorResId;
    private final String colorName;
    public static final d GREEN = new d("GREEN", 0, "primaryContainer", R.color.kds_sema_color_primary_container);
    public static final d DARK_GREEN = new d("DARK_GREEN", 1, "onPrimary", R.color.kds_sema_color_on_primary);
    public static final d DEFAULT = new d("DEFAULT", 2, "background", R.color.kds_sema_color_background);

    private static final /* synthetic */ d[] $values() {
        return new d[]{GREEN, DARK_GREEN, DEFAULT};
    }

    static {
        d[] dVarArr$values = $values();
        $VALUES = dVarArr$values;
        $ENTRIES = g0.d(dVarArr$values);
        Companion = new c();
    }

    private d(String str, int i, String str2, int i2) {
        this.colorName = str2;
        this.backgroundColorResId = i2;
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

    public final int getBackgroundColorResId() {
        return this.backgroundColorResId;
    }

    public final String getColorName() {
        return this.colorName;
    }
}
