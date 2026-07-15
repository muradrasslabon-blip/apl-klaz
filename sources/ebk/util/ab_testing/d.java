package ebk.util.ab_testing;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final c Companion;
    private final String testCode;
    private final String testName;
    public static final d PostAdCategoryHints = new d("PostAdCategoryHints", 0, "BAND-8476-no-images-hint", "2037");
    public static final d AllowCategoryChangeInEdit = new d("AllowCategoryChangeInEdit", 1, "BAND-8637-edit-category", "2046");
    public static final d ShowNewConversations = new d("ShowNewConversations", 2, "android_show_new_messagebox", "2109");
    public static final d AAVerification = new d("AAVerification", 3, "a-a-verification", "2115");
    public static final d Qa = new d("Qa", 4, "android_qa_aa", "2110");
    public static final d QaIgnoreConsent = new d("QaIgnoreConsent", 5, "android_qa_aa_ignore_consent", "2111");
    public static final d AndroidVerification = new d("AndroidVerification", 6, "katpf-968_android-verification", "2120");
    public static final d SearchBoxInAdInsertion = new d("SearchBoxInAdInsertion", 7, "band-10904_search_box_ad_insertion", "2125");
    public static final d BuyerFlowFilterParamsExtension = new d("BuyerFlowFilterParamsExtension", 8, "band-10963_buyer_flow_filter_params_extension", "2127");
    public static final d SrpUseEnrichedEmbeddingsHybridSearch = new d("SrpUseEnrichedEmbeddingsHybridSearch", 9, "search-klue-1221-new-template-for-hybrid-search", "3009");
    public static final d IntoWow = new d("IntoWow", 10, "liberty-intowow", null);
    public static final d ConfiantOnAndroid = new d("ConfiantOnAndroid", 11, "CONFIANT_ON_ANDROID", null);
    public static final d ABCInteractionRating = new d("ABCInteractionRating", 12, "band-11490_new_interaction_rating", "2130");
    public static final d BundlesSelection = new d("BundlesSelection", 13, "band-11384_private_bundles", "2133");
    public static final d BuyerFlowSecondEntryPointExtension = new d("BuyerFlowSecondEntryPointExtension", 14, "band-11411_buyer_flow_second_entry_point", "2135");
    public static final d NewExtendedCategorySecondEntryPointExtension = new d("NewExtendedCategorySecondEntryPointExtension", 15, "band-11540_extended_category_aabc_test", "3006");
    public static final d KAREPreciseLocation = new d("KAREPreciseLocation", 16, "kare-3281_re_location_precision", "3016");
    public static final d SrpAutosWideCards = new d("SrpAutosWideCards", 17, "band-10947_srp_autos_full_width", "2102");
    public static final d SrpMultipleAttributes = new d("SrpMultipleAttributes", 18, "band-11175_srp_multiple_attributes", "2128");
    public static final d DisplaySimilarAds = new d("DisplaySimilarAds", 19, "band-11397_similar_ads", "2134");
    public static final d SrpVehicleHighlights = new d("SrpVehicleHighlights", 20, "band-11663_vehicle_highlights", "3014");
    public static final d AlmostWithinYourBudget = new d("AlmostWithinYourBudget", 21, "band-11919_almost_within_your_budget", "3026");
    public static final d ProSellerBadgesV2 = new d("ProSellerBadgesV2", 22, "orng-771_radio-badges", "3008");

    private static final /* synthetic */ d[] $values() {
        return new d[]{PostAdCategoryHints, AllowCategoryChangeInEdit, ShowNewConversations, AAVerification, Qa, QaIgnoreConsent, AndroidVerification, SearchBoxInAdInsertion, BuyerFlowFilterParamsExtension, SrpUseEnrichedEmbeddingsHybridSearch, IntoWow, ConfiantOnAndroid, ABCInteractionRating, BundlesSelection, BuyerFlowSecondEntryPointExtension, NewExtendedCategorySecondEntryPointExtension, KAREPreciseLocation, SrpAutosWideCards, SrpMultipleAttributes, DisplaySimilarAds, SrpVehicleHighlights, AlmostWithinYourBudget, ProSellerBadgesV2};
    }

    static {
        d[] dVarArr$values = $values();
        $VALUES = dVarArr$values;
        $ENTRIES = g0.d(dVarArr$values);
        Companion = new c();
    }

    private d(String str, int i, String str2, String str3) {
        this.testName = str2;
        this.testCode = str3;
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

    public final String getTestCode() {
        return this.testCode;
    }

    public final String getTestName() {
        return this.testName;
    }
}
