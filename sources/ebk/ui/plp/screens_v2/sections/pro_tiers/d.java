package ebk.ui.plp.screens_v2.sections.pro_tiers;

import com.ebay.kleinanzeigen.R;
import ebk.data.entities.models.user_profile.i;
import io.ktor.http.g0;
import java.util.Collections;
import java.util.Map;
import kotlin.collections.h0;
import kotlin.collections.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.m;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class d {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final d AD_FREE_ARTICLE_PAGE;
    public static final d AD_FREE_PRODUCT_PAGE;
    public static final d AD_STATISTICS;
    public static final d BASIC_AUTOMATIC_LIFTING;
    public static final d BASIC_DETAILED_COMPANY_PAGE;
    public static final d BASIC_OWN_PRO_URL;
    public static final d BASIC_UNLIMITED_RUN_TIME;
    public static final d CONVENIENT_AD_MANAGEMENT;
    public static final d EXCLUSIVE_VISIBILITY_PACKAGES;
    public static final d HOMEPAGE_PLACEMENT_IN_CATEGORIES;
    public static final d POWER_FOLLOWER_COMMUNICATION;
    public static final d POWER_HOMEPAGE_PLACEMENT;
    public static final d POWER_PERMANENT_TOP_ADS;
    public static final d POWER_VENDOR_PREVIEW;
    public static final d PREMIUM_AD_FREE_PRODUCT_PAGE;
    public static final d PREMIUM_CUSTOMIZED_COMPANY_PAGE;
    public static final d PREMIUM_ENHANCED_AD;
    public static final d PREMIUM_PERMANENT_TOP_ADS;
    public static final d SALES_LABELS;
    public static final d SALES_SIGN_WITH_QR_CODE;
    private final Integer descriptionResId;
    private final int imageResId;
    private final Map<i, Integer> orderPerProduct;
    private final int titleResId;

    private static final /* synthetic */ d[] $values() {
        return new d[]{BASIC_DETAILED_COMPANY_PAGE, BASIC_UNLIMITED_RUN_TIME, BASIC_OWN_PRO_URL, BASIC_AUTOMATIC_LIFTING, POWER_HOMEPAGE_PLACEMENT, POWER_FOLLOWER_COMMUNICATION, POWER_VENDOR_PREVIEW, POWER_PERMANENT_TOP_ADS, PREMIUM_AD_FREE_PRODUCT_PAGE, PREMIUM_CUSTOMIZED_COMPANY_PAGE, PREMIUM_ENHANCED_AD, PREMIUM_PERMANENT_TOP_ADS, HOMEPAGE_PLACEMENT_IN_CATEGORIES, AD_STATISTICS, AD_FREE_PRODUCT_PAGE, SALES_LABELS, CONVENIENT_AD_MANAGEMENT, SALES_SIGN_WITH_QR_CODE, EXCLUSIVE_VISIBILITY_PACKAGES, AD_FREE_ARTICLE_PAGE};
    }

    static {
        Integer numValueOf = Integer.valueOf(R.string.ka_plp_v2_pro_package_basic_desc_2_description_long);
        i iVar = i.PRO_BASIC;
        m mVar = new m(iVar, 0);
        i iVar2 = i.PRO_TRIAL;
        BASIC_DETAILED_COMPANY_PAGE = new b("BASIC_DETAILED_COMPANY_PAGE", 0, R.string.ka_plp_v2_pro_package_basic_desc_2_label_summarized, numValueOf, R.drawable.ka_image_pro_detailed_company_page, p0.d(mVar, new m(iVar2, 0)), null);
        Integer numValueOf2 = Integer.valueOf(R.string.ka_plp_v2_pro_package_basic_desc_3_description_long);
        Map mapSingletonMap = Collections.singletonMap(iVar, 1);
        mapSingletonMap.getClass();
        BASIC_UNLIMITED_RUN_TIME = new d("BASIC_UNLIMITED_RUN_TIME", 1, R.string.ka_plp_v2_pro_package_basic_desc_3_label_summarized, numValueOf2, R.drawable.ka_image_pro_feature_unlimited_run_time, mapSingletonMap);
        BASIC_OWN_PRO_URL = new c("BASIC_OWN_PRO_URL", 2, R.string.ka_plp_v2_pro_package_basic_desc_9_label_summarized, Integer.valueOf(R.string.ka_plp_v2_pro_package_basic_desc_9_description_long), R.drawable.ka_image_pro_feature_own_pro_url, p0.d(new m(iVar, 2), new m(iVar2, 3)), null);
        Integer numValueOf3 = Integer.valueOf(R.string.ka_plp_v2_pro_package_basic_desc_4_description_long);
        Map mapSingletonMap2 = Collections.singletonMap(iVar, 3);
        mapSingletonMap2.getClass();
        BASIC_AUTOMATIC_LIFTING = new d("BASIC_AUTOMATIC_LIFTING", 3, R.string.ka_plp_v2_pro_package_basic_desc_4_summarized, numValueOf3, R.drawable.ka_image_pro_feature_automatic_lifting, mapSingletonMap2);
        Integer numValueOf4 = Integer.valueOf(R.string.ka_plp_v2_pro_package_power_desc_1_description_long);
        i iVar3 = i.PRO_POWER;
        Map mapSingletonMap3 = Collections.singletonMap(iVar3, 0);
        mapSingletonMap3.getClass();
        POWER_HOMEPAGE_PLACEMENT = new d("POWER_HOMEPAGE_PLACEMENT", 4, R.string.ka_plp_v2_pro_package_power_desc_1_label, numValueOf4, R.drawable.ka_image_pro_feature_homepage_placement, mapSingletonMap3);
        Integer numValueOf5 = Integer.valueOf(R.string.ka_plp_v2_pro_package_power_desc_2_description_long);
        Map mapSingletonMap4 = Collections.singletonMap(iVar3, 1);
        mapSingletonMap4.getClass();
        POWER_FOLLOWER_COMMUNICATION = new d("POWER_FOLLOWER_COMMUNICATION", 5, R.string.ka_plp_v2_pro_package_power_desc_2_label, numValueOf5, R.drawable.ka_image_pro_feature_follower_communication, mapSingletonMap4);
        Integer numValueOf6 = Integer.valueOf(R.string.ka_plp_v2_pro_package_power_desc_4_description_long);
        Map mapSingletonMap5 = Collections.singletonMap(iVar3, 2);
        mapSingletonMap5.getClass();
        POWER_VENDOR_PREVIEW = new d("POWER_VENDOR_PREVIEW", 6, R.string.ka_plp_v2_pro_package_power_desc_4_label, numValueOf6, R.drawable.ka_image_pro_feature_vendor_preview_in_search_results, mapSingletonMap5);
        Integer numValueOf7 = Integer.valueOf(R.string.ka_plp_v2_pro_package_power_desc_5_description_long);
        Map mapSingletonMap6 = Collections.singletonMap(iVar3, 3);
        mapSingletonMap6.getClass();
        POWER_PERMANENT_TOP_ADS = new d("POWER_PERMANENT_TOP_ADS", 7, R.string.ka_plp_v2_pro_package_power_desc_5_label_summarized, numValueOf7, R.drawable.ka_image_pro_feature_permanent_top_ads, mapSingletonMap6);
        Integer numValueOf8 = Integer.valueOf(R.string.ka_plp_v2_pro_package_premium_desc_3_description_long);
        i iVar4 = i.PRO_PREMIUM;
        Map mapSingletonMap7 = Collections.singletonMap(iVar4, 0);
        mapSingletonMap7.getClass();
        PREMIUM_AD_FREE_PRODUCT_PAGE = new d("PREMIUM_AD_FREE_PRODUCT_PAGE", 8, R.string.ka_plp_v2_pro_package_premium_desc_3_label, numValueOf8, R.drawable.ka_image_pro_feature_ad_free_product_page, mapSingletonMap7);
        Map mapSingletonMap8 = Collections.singletonMap(iVar4, 1);
        mapSingletonMap8.getClass();
        PREMIUM_CUSTOMIZED_COMPANY_PAGE = new d("PREMIUM_CUSTOMIZED_COMPANY_PAGE", 9, R.string.ka_plp_v2_pro_package_premium_desc_2_label_summarized, null, R.drawable.ka_image_pro_feature_customized_company_page, mapSingletonMap8, 2, null);
        Integer numValueOf9 = Integer.valueOf(R.string.ka_plp_v2_pro_package_premium_desc_4_description_long);
        Map mapSingletonMap9 = Collections.singletonMap(iVar4, 2);
        mapSingletonMap9.getClass();
        PREMIUM_ENHANCED_AD = new d("PREMIUM_ENHANCED_AD", 10, R.string.ka_plp_v2_pro_package_premium_desc_4_label_summarized, numValueOf9, R.drawable.ka_image_pro_feature_enhanced_ad, mapSingletonMap9);
        Integer numValueOf10 = Integer.valueOf(R.string.ka_plp_v2_pro_package_premium_desc_1_description_long);
        Map mapSingletonMap10 = Collections.singletonMap(iVar4, 3);
        mapSingletonMap10.getClass();
        PREMIUM_PERMANENT_TOP_ADS = new d("PREMIUM_PERMANENT_TOP_ADS", 11, R.string.ka_plp_v2_pro_package_premium_desc_1_label_summarized, numValueOf10, R.drawable.ka_image_pro_feature_permanent_top_ads, mapSingletonMap10);
        Integer numValueOf11 = Integer.valueOf(R.string.ka_plp_v2_pro_package_basic_desc_7_description_long);
        Map mapSingletonMap11 = Collections.singletonMap(iVar2, 1);
        mapSingletonMap11.getClass();
        HOMEPAGE_PLACEMENT_IN_CATEGORIES = new d("HOMEPAGE_PLACEMENT_IN_CATEGORIES", 12, R.string.ka_plp_v2_pro_package_basic_desc_7_label, numValueOf11, R.drawable.ka_image_pro_feature_homepage_placement_in_categories, mapSingletonMap11);
        Integer numValueOf12 = Integer.valueOf(R.string.ka_plp_v2_pro_package_basic_desc_6_description_long);
        Map mapSingletonMap12 = Collections.singletonMap(iVar2, 2);
        mapSingletonMap12.getClass();
        AD_STATISTICS = new d("AD_STATISTICS", 13, R.string.ka_plp_v2_pro_package_basic_desc_6_label, numValueOf12, R.drawable.ka_image_pro_feature_ad_statistics, mapSingletonMap12);
        Integer numValueOf13 = Integer.valueOf(R.string.ka_plp_v2_pro_package_premium_desc_5_description_long);
        Map mapSingletonMap13 = Collections.singletonMap(iVar2, 3);
        mapSingletonMap13.getClass();
        AD_FREE_PRODUCT_PAGE = new d("AD_FREE_PRODUCT_PAGE", 14, R.string.ka_plp_v2_pro_package_premium_desc_5_label, numValueOf13, R.drawable.ka_image_pro_feature_ad_free_product_page, mapSingletonMap13);
        Integer numValueOf14 = Integer.valueOf(R.string.ka_plp_v2_pro_package_basic_desc_11_description_long);
        Map mapSingletonMap14 = Collections.singletonMap(iVar2, 4);
        mapSingletonMap14.getClass();
        SALES_LABELS = new d("SALES_LABELS", 15, R.string.ka_plp_v2_pro_package_basic_desc_11_label, numValueOf14, R.drawable.ka_image_pro_feature_sales_labels, mapSingletonMap14);
        Integer numValueOf15 = Integer.valueOf(R.string.ka_plp_v2_pro_package_basic_desc_1_description_long);
        Map mapSingletonMap15 = Collections.singletonMap(iVar2, 5);
        mapSingletonMap15.getClass();
        CONVENIENT_AD_MANAGEMENT = new d("CONVENIENT_AD_MANAGEMENT", 16, R.string.ka_plp_v2_pro_package_basic_desc_1_label, numValueOf15, R.drawable.ka_image_pro_feature_convenient_ad_management, mapSingletonMap15);
        Integer numValueOf16 = Integer.valueOf(R.string.ka_plp_v2_pro_package_basic_desc_5_description_long);
        Map mapSingletonMap16 = Collections.singletonMap(iVar2, 6);
        mapSingletonMap16.getClass();
        SALES_SIGN_WITH_QR_CODE = new d("SALES_SIGN_WITH_QR_CODE", 17, R.string.ka_plp_v2_pro_package_basic_desc_5_label, numValueOf16, R.drawable.ka_image_pro_feature_sales_sign_with_qr_code, mapSingletonMap16);
        EXCLUSIVE_VISIBILITY_PACKAGES = new d("EXCLUSIVE_VISIBILITY_PACKAGES", 18, R.string.ka_plp_v2_pro_package_basic_desc_8_label, Integer.valueOf(R.string.ka_plp_v2_pro_package_basic_desc_8_description_long), R.drawable.ka_image_pro_feature_exclusive_visibility_packages, null, 8, null);
        AD_FREE_ARTICLE_PAGE = new d("AD_FREE_ARTICLE_PAGE", 19, R.string.ka_plp_v2_pro_package_basic_desc_10_label, Integer.valueOf(R.string.ka_plp_v2_pro_package_basic_desc_10_description_long), R.drawable.ka_image_pro_feature_ad_free_advertising_page, null, 8, null);
        d[] dVarArr$values = $values();
        $VALUES = dVarArr$values;
        $ENTRIES = g0.d(dVarArr$values);
    }

    public /* synthetic */ d(String str, int i, int i2, Integer num, int i3, Map map, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, (i4 & 2) != 0 ? null : num, i3, (i4 & 8) != 0 ? h0.a : map);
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

    public final Integer getDescriptionResId() {
        return this.descriptionResId;
    }

    public final int getImageResId() {
        return this.imageResId;
    }

    public final Map<i, Integer> getOrderPerProduct() {
        return this.orderPerProduct;
    }

    public final int getTitleResId() {
        return this.titleResId;
    }

    public int titleRes(i iVar) {
        iVar.getClass();
        return this.titleResId;
    }

    private d(String str, int i, int i2, Integer num, int i3, Map map) {
        this.titleResId = i2;
        this.descriptionResId = num;
        this.imageResId = i3;
        this.orderPerProduct = map;
    }

    public /* synthetic */ d(String str, int i, int i2, Integer num, int i3, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, num, i3, map);
    }
}
