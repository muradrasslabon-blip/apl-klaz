package ebk.ui.notification_center.state;

import com.ebay.kleinanzeigen.R;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    private final int resId;
    public static final a All = new a("All", 0, R.string.kc_nc_filter_all);
    public static final a PriceDrop = new a("PriceDrop", 1, R.string.kc_nc_filter_price_drop);
    public static final a Unread = new a("Unread", 2, R.string.kc_nc_filter_unread);
    public static final a SavedSearch = new a("SavedSearch", 3, R.string.kc_nc_filter_saved_search);

    private static final /* synthetic */ a[] $values() {
        return new a[]{All, PriceDrop, Unread, SavedSearch};
    }

    static {
        a[] aVarArr$values = $values();
        $VALUES = aVarArr$values;
        $ENTRIES = g0.d(aVarArr$values);
    }

    private a(String str, int i, int i2) {
        this.resId = i2;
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

    public final int getResId() {
        return this.resId;
    }
}
