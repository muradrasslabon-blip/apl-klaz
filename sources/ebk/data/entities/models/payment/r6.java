package ebk.data.entities.models.payment;

import com.ebay.kleinanzeigen.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g(with = q6.class)
public final class r6 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ r6[] $VALUES;
    public static final p6 Companion;
    private final int backgroundColorResId;
    private final int iconColorResId;
    public static final r6 GREEN = new r6("GREEN", 0, R.color.kds_sema_color_on_primary_container, R.color.kds_sema_color_primary_container);
    public static final r6 YELLOW = new r6("YELLOW", 1, R.color.kds_sema_color_on_accent_container, R.color.kds_sema_color_accent_container);
    public static final r6 GRAY = new r6("GRAY", 2, R.color.kds_sema_color_on_surface_subdued, R.color.kds_sema_color_surface_subdued);

    private static final /* synthetic */ r6[] $values() {
        return new r6[]{GREEN, YELLOW, GRAY};
    }

    static {
        r6[] r6VarArr$values = $values();
        $VALUES = r6VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(r6VarArr$values);
        Companion = new p6();
    }

    private r6(String str, int i, int i2, int i3) {
        this.iconColorResId = i2;
        this.backgroundColorResId = i3;
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static r6 valueOf(String str) {
        return (r6) Enum.valueOf(r6.class, str);
    }

    public static r6[] values() {
        return (r6[]) $VALUES.clone();
    }

    public final int getBackgroundColorResId() {
        return this.backgroundColorResId;
    }

    public final int getIconColorResId() {
        return this.iconColorResId;
    }
}
