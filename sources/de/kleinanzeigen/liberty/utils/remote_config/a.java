package de.kleinanzeigen.liberty.utils.remote_config;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a LibertyAmazonGeoLocationUsageEnabled;
    public static final a LibertyConfiantEnabled;
    public static final a LibertyConfiantNativeScanEnabled;
    public static final a LibertyEuidEnabled;
    public static final a LibertyPlatinumAdpEnabled;
    public static final a LibertyPlatinumHistoricalSearchQueriesEnabled;
    public static final a LibertyPlatinumRenderedImpressionsEnabled;
    public static final a LibertyPlatinumViewableImpressionsEnabled;
    public static final a LibertyReportingGroupPercent;
    public static final a LibertyViewModelPreFetchingEnabled;
    public static final a UsePrebidOmidPartnerTargeting;
    private final String key;

    static {
        a aVar = new a("LibertyViewModelPreFetchingEnabled", 0, "liberty_viewmodel_prefetching_enabled");
        LibertyViewModelPreFetchingEnabled = aVar;
        a aVar2 = new a("UsePrebidOmidPartnerTargeting", 1, "use_prebid_omid_partner_targeting");
        UsePrebidOmidPartnerTargeting = aVar2;
        a aVar3 = new a("LibertyReportingGroupPercent", 2, "liberty_reporting_group_percent");
        LibertyReportingGroupPercent = aVar3;
        a aVar4 = new a("LibertyAmazonGeoLocationUsageEnabled", 3, "liberty_amazon_geo_location_enabled");
        LibertyAmazonGeoLocationUsageEnabled = aVar4;
        a aVar5 = new a("LibertyPlatinumHistoricalSearchQueriesEnabled", 4, "liberty_platinum_historical_search_queries_enabled");
        LibertyPlatinumHistoricalSearchQueriesEnabled = aVar5;
        a aVar6 = new a("LibertyEuidEnabled", 5, "android_liberty_euid_enabled");
        LibertyEuidEnabled = aVar6;
        a aVar7 = new a("LibertyPlatinumRenderedImpressionsEnabled", 6, "android_liberty_platinum_rendered_impressions_enabled");
        LibertyPlatinumRenderedImpressionsEnabled = aVar7;
        a aVar8 = new a("LibertyPlatinumViewableImpressionsEnabled", 7, "android_liberty_platinum_viewable_impressions_enabled");
        LibertyPlatinumViewableImpressionsEnabled = aVar8;
        a aVar9 = new a("LibertyConfiantEnabled", 8, "android_liberty_confiant_enabled");
        LibertyConfiantEnabled = aVar9;
        a aVar10 = new a("LibertyConfiantNativeScanEnabled", 9, "android_liberty_confiant_native_scan_enabled");
        LibertyConfiantNativeScanEnabled = aVar10;
        a aVar11 = new a("LibertyPlatinumAdpEnabled", 10, "android_liberty_platinum_adp_enabled");
        LibertyPlatinumAdpEnabled = aVar11;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11};
        $VALUES = aVarArr;
        $ENTRIES = new kotlin.enums.b(aVarArr);
    }

    public a(String str, int i, String str2) {
        this.key = str2;
    }

    public static kotlin.enums.a a() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    public final String b() {
        return this.key;
    }
}
