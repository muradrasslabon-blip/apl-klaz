package ebk.ui.pro_trial.quota;

import com.ebay.kleinanzeigen.R;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    private final int iconResId;
    private final int quotaResId;
    private final int titleResId;
    public static final c HOUSE_AND_GARDEN = new c("HOUSE_AND_GARDEN", 0, R.drawable.kds_category_house_and_garden, R.string.ka_pro_trial_package_quota_category_title_house_and_garden, R.string.ka_pro_trial_package_quota_category_ad_count_house_and_garden);
    public static final c SERVICES = new c("SERVICES", 1, R.drawable.kds_category_services, R.string.ka_pro_trial_package_quota_category_title_services, R.string.ka_pro_trial_package_quota_category_ad_count_services);
    public static final c JOBS = new c("JOBS", 2, R.drawable.kds_category_jobs, R.string.ka_pro_trial_package_quota_category_title_jobs, R.string.ka_pro_trial_package_quota_category_ad_count_jobs);
    public static final c VEHICLES = new c("VEHICLES", 3, R.drawable.ic_category_vehicles, R.string.ka_pro_trial_package_quota_category_title_vehicles, R.string.ka_pro_trial_package_quota_category_ad_count_vehicles);
    public static final c VEHICLE_ACCESSORIES = new c("VEHICLE_ACCESSORIES", 4, R.drawable.ic_category_vehicle_accessories, R.string.ka_pro_trial_package_quota_category_title_vehicle_accessories, R.string.ka_pro_trial_package_quota_category_ad_count_goods_vehicle_accessories);

    private static final /* synthetic */ c[] $values() {
        return new c[]{HOUSE_AND_GARDEN, SERVICES, JOBS, VEHICLES, VEHICLE_ACCESSORIES};
    }

    static {
        c[] cVarArr$values = $values();
        $VALUES = cVarArr$values;
        $ENTRIES = g0.d(cVarArr$values);
    }

    private c(String str, int i, int i2, int i3, int i4) {
        this.iconResId = i2;
        this.titleResId = i3;
        this.quotaResId = i4;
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

    public final int getIconResId() {
        return this.iconResId;
    }

    public final int getQuotaResId() {
        return this.quotaResId;
    }

    public final int getTitleResId() {
        return this.titleResId;
    }
}
