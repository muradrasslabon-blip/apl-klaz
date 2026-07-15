package ebk.core.tracking.meridian.constants;

import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ f[] $VALUES;
    public static final f None = new f("None", 0);
    public static final f Homepage = new f("Homepage", 1);
    public static final f HomepageCategory = new f("HomepageCategory", 2);
    public static final f HomeBrowse = new f("HomeBrowse", 3);
    public static final f HomeSearch = new f("HomeSearch", 4);
    public static final f LocationMain = new f("LocationMain", 5);
    public static final f ResultsBrowse = new f("ResultsBrowse", 6);
    public static final f ResultsSearch = new f("ResultsSearch", 7);
    public static final f RefineCategory = new f("RefineCategory", 8);
    public static final f RefineLocationMain = new f("RefineLocationMain", 9);
    public static final f RefineMain = new f("RefineMain", 10);
    public static final f RefineCompact = new f("RefineCompact", 11);
    public static final f SavedSearches = new f("SavedSearches", 12);
    public static final f C2BSearchLocation = new f("C2BSearchLocation", 13);
    public static final f C2BRegionNotSupported = new f("C2BRegionNotSupported", 14);
    public static final f C2BLeadContactForm = new f("C2BLeadContactForm", 15);
    public static final f PostAdImages = new f("PostAdImages", 16);
    public static final f PostAdCategory = new f("PostAdCategory", 17);
    public static final f EditAdCategory = new f("EditAdCategory", 18);
    public static final f PostAdAI = new f("PostAdAI", 19);
    public static final f MyAdsMain = new f("MyAdsMain", 20);
    public static final f OrderOptions = new f("OrderOptions", 21);
    public static final f VIP = new f("VIP", 22);
    public static final f sVIP = new f("sVIP", 23);
    public static final f MessageCenter = new f("MessageCenter", 24);
    public static final f AdConversation = new f("AdConversation", 25);
    public static final f Watchlist = new f("Watchlist", 26);
    public static final f ResultsSeller = new f("ResultsSeller", 27);
    public static final f VIPGallery = new f("VIPGallery", 28);
    public static final f VIPVideo = new f("VIPVideo", 29);
    public static final f Login = new f("Login", 30);
    public static final f AccountTypeForm = new f("AccountTypeForm", 31);
    public static final f AccessibilityStatement = new f("AccessibilityStatement", 32);
    public static final f AccountType = new f("AccountType", 33);
    public static final f OrderOptionDetails = new f("OrderOptionDetails", 34);
    public static final f Other = new f("Other", 35);
    public static final f MapVIPGallery = new f("MapVIPGallery", 36);
    public static final f LegalInfo = new f("LegalInfo", 37);
    public static final f EditAdForm = new f("EditAdForm", 38);
    public static final f EditAdImages = new f("EditAdImages", 39);
    public static final f EditAdPreview = new f("EditAdPreview", 40);
    public static final f EditAdContactForm = new f("EditAdContactForm", 41);
    public static final f EditAdContact = new f("EditAdContact", 42);
    public static final f EditAdFeatures = new f("EditAdFeatures", 43);
    public static final f PostAdForm = new f("PostAdForm", 44);
    public static final f PostAdPreview = new f("PostAdPreview", 45);
    public static final f PostAdContactForm = new f("PostAdContactForm", 46);
    public static final f PostAdContact = new f("PostAdContact", 47);
    public static final f PostAdFeatures = new f("PostAdFeatures", 48);
    public static final f PostAdPreviewGallery = new f("PostAdPreviewGallery", 49);
    public static final f UserRegistration = new f("UserRegistration", 50);
    public static final f UserRegistrationForm = new f("UserRegistrationForm", 51);
    public static final f UserRegistrationSuccess = new f("UserRegistrationSuccess", 52);
    public static final f UserRegistrationFailure = new f("UserRegistrationFailure", 53);
    public static final f PasswordChange = new f("PasswordChange", 54);
    public static final f PasswordReset = new f("PasswordReset", 55);
    public static final f RefinePrice = new f("RefinePrice", 56);
    public static final f FollowUser = new f("FollowUser", 57);
    public static final f PushNotification = new f("PushNotification", 58);
    public static final f AppPermissions = new f("AppPermissions", 59);
    public static final f Rate = new f("Rate", 60);
    public static final f RateFeedback = new f("RateFeedback", 61);
    public static final f RatePublic = new f("RatePublic", 62);
    public static final f DeveloperOptions = new f("DeveloperOptions", 63);
    public static final f Email = new f("Email", 64);
    public static final f Consent = new f("Consent", 65);
    public static final f GDPRBanner = new f("GDPRBanner", 66);
    public static final f AuthenticationSelection = new f("AuthenticationSelection", 67);
    public static final f PasswordForgotten = new f("PasswordForgotten", 68);
    public static final f PasswordForgottenSuccess = new f("PasswordForgottenSuccess", 69);
    public static final f PasswordResetInfo = new f("PasswordResetInfo", 70);
    public static final f PasswordChangeRequired = new f("PasswordChangeRequired", 71);
    public static final f SoldSuccess = new f("SoldSuccess", 72);
    public static final f NotificationCenter = new f("NotificationCenter", 73);
    public static final f Exit = new f("Exit", 74);
    public static final f SafePaymentInfo = new f("SafePaymentInfo", 75);
    public static final f RequestPayment = new f("RequestPayment", 76);
    public static final f AcceptPayment = new f("AcceptPayment", 77);
    public static final f AcceptedPayment = new f("AcceptedPayment", 78);
    public static final f AcceptedPaymentLoading = new f("AcceptedPaymentLoading", 79);
    public static final f PushOptInOverlay = new f("PushOptInOverlay", 80);
    public static final f KYCStep1 = new f("KYCStep1", 81);
    public static final f KYCStep2 = new f("KYCStep2", 82);
    public static final f KYCStep3 = new f("KYCStep3", 83);
    public static final f KYCStep4 = new f("KYCStep4", 84);
    public static final f KYCLoading = new f("KYCLoading", 85);
    public static final f KYCUpdate = new f("KYCUpdate", 86);
    public static final f KYCBottomSheetInfo = new f("KYCBottomSheetInfo", 87);
    public static final f KYCVerificationSuccess = new f("KYCVerificationSuccess", 88);
    public static final f KycInfo = new f("KycInfo", 89);
    public static final f KycForm = new f("KycForm", 90);
    public static final f DisputeInfo = new f("DisputeInfo", 91);
    public static final f DisputeCenterTimelineGallery = new f("DisputeCenterTimelineGallery", 92);
    public static final f RefundInfo = new f("RefundInfo", 93);
    public static final f SEPADetails = new f("SEPADetails", 94);
    public static final f ReportConversation = new f("ReportConversation", 95);
    public static final f ReportConversationInfo = new f("ReportConversationInfo", 96);
    public static final f ReportConversationDone = new f("ReportConversationDone", 97);
    public static final f CameraPage = new f("CameraPage", 98);
    public static final f PaymentStatusDisplay = new f("PaymentStatusDisplay", 99);
    public static final f PaymentIntro = new f("PaymentIntro", 100);
    public static final f ReportAd = new f("ReportAd", FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS);
    public static final f ReportAdInfo = new f("ReportAdInfo", 102);
    public static final f ReportAdDone = new f("ReportAdDone", FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT);
    public static final f AddressBook = new f("AddressBook", 104);
    public static final f EnterDeliveryAddress = new f("EnterDeliveryAddress", 105);
    public static final f SelectReturnAddress = new f("SelectReturnAddress", FacebookMediationAdapter.ERROR_WRONG_NATIVE_TYPE);
    public static final f PhoneVerificationPreScreen = new f("PhoneVerificationPreScreen", FacebookMediationAdapter.ERROR_NULL_CONTEXT);
    public static final f PhoneVerificationPreFlow = new f("PhoneVerificationPreFlow", FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS);
    public static final f PhoneVerificationStep1 = new f("PhoneVerificationStep1", FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD);
    public static final f PhoneVerificationStep2 = new f("PhoneVerificationStep2", FacebookMediationAdapter.ERROR_FAILED_TO_PRESENT_AD);
    public static final f ShowQrCode = new f("ShowQrCode", FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION);
    public static final f BuyNowIntroP1 = new f("BuyNowIntroP1", 112);
    public static final f BuyNowIntroP2 = new f("BuyNowIntroP2", 113);
    public static final f BuyNowIntroP3 = new f("BuyNowIntroP3", 114);
    public static final f BuyNowIntroP4 = new f("BuyNowIntroP4", 115);
    public static final f Lite2fa = new f("Lite2fa", 116);
    public static final f Lite2faLoginDenied = new f("Lite2faLoginDenied", 117);
    public static final f Lite2faLoginConfirmed = new f("Lite2faLoginConfirmed", 118);
    public static final f Lite2faNewDeviceDetectedUserPrompt = new f("Lite2faNewDeviceDetectedUserPrompt", 119);
    public static final f PromoEngineInterstitial = new f("PromoEngineInterstitial", 120);
    public static final f BuyNowOverview = new f("BuyNowOverview", 121);
    public static final f UserSurveyFlow = new f("UserSurveyFlow", 122);
    public static final f TnsWarningChatPopupShow = new f("TnsWarningChatPopupShow", 123);
    public static final f ComposeMessage = new f("ComposeMessage", 124);
    public static final f SubscriptionPackageInfo = new f("SubscriptionPackageInfo", 125);
    public static final f DeleteAccount = new f("DeleteAccount", 126);
    public static final f PROProductLandingPage = new f("PROProductLandingPage", 127);
    public static final f PROBookingFormStep1 = new f("PROBookingFormStep1", UserVerificationMethods.USER_VERIFY_PATTERN);
    public static final f PROBookingFormStep2 = new f("PROBookingFormStep2", 129);
    public static final f PROBookingFormStep3 = new f("PROBookingFormStep3", 130);
    public static final f PROBookingFormSuccess = new f("PROBookingFormSuccess", 131);
    public static final f PROUpgradeSuccess = new f("PROUpgradeSuccess", 132);
    public static final f PROUpgradeStep1 = new f("PROUpgradeStep1", 133);
    public static final f PaymentSettings = new f("PaymentSettings", 134);
    public static final f ArticlePage = new f("ArticlePage", 135);
    public static final f Article = new f("Article", 136);
    public static final f PriceCalculatorForm = new f("PriceCalculatorForm", 137);
    public static final f PriceCalculatorC2BForm = new f("PriceCalculatorC2BForm", 138);
    public static final f PriceCalculatorC2BSuccess = new f("PriceCalculatorC2BSuccess", 139);
    public static final f TrxOverview = new f("TrxOverview", 140);
    public static final f VisibilityFeatureModal = new f("VisibilityFeatureModal", 141);
    public static final f AdExtensionCart = new f("AdExtensionCart", 142);
    public static final f RealEstateBooking = new f("RealEstateBooking", 143);
    public static final f AdDetailPage = new f("AdDetailPage", 144);
    public static final f ShoppingCart = new f("ShoppingCart", 145);
    public static final f AvailabilityRadiusSelection = new f("AvailabilityRadiusSelection", 146);
    public static final f SearchEntryMask = new f("SearchEntryMask", 147);
    public static final f AdComparison = new f("AdComparison", 148);
    public static final f AdComparisonGallery = new f("AdComparisonGallery", 149);
    public static final f ProjectPage = new f("ProjectPage", 150);
    public static final f BusinessPortal = new f("BusinessPortal", 151);
    public static final f UnitPage = new f("UnitPage", 152);
    public static final f UserTargeting = new f("UserTargeting", 153);
    public static final f AdFreeSubscriptionLanding = new f("AdFreeSubscriptionLanding", 154);
    public static final f AdFreeSubscription = new f("AdFreeSubscription", 155);
    public static final f LoginBlockedUser = new f("LoginBlockedUser", 156);
    public static final f LoginMarkedForDeletion = new f("LoginMarkedForDeletion", 157);
    public static final f SimilarAds = new f("SimilarAds", 158);
    public static final f LegalInformationSettings = new f("LegalInformationSettings", 159);
    public static final f AdyenCheckoutFailed = new f("AdyenCheckoutFailed", 160);
    public static final f AdyenCheckoutSuccess = new f("AdyenCheckoutSuccess", 161);
    public static final f ProductSafety = new f("ProductSafety", 162);
    public static final f PostAdVisBundle = new f("PostAdVisBundle", 163);
    public static final f PostAdStripePayment = new f("PostAdStripePayment", 164);
    public static final f ProductManufacturer = new f("ProductManufacturer", 165);
    public static final f ProductManufacturerCreate = new f("ProductManufacturerCreate", 166);
    public static final f ProductManufacturerEdit = new f("ProductManufacturerEdit", 167);
    public static final f ProductWarnings = new f("ProductWarnings", 168);
    public static final f PROBookingTrial = new f("PROBookingTrial", 169);
    public static final f ViewItemPageSellerSurvey = new f("ViewItemPageSellerSurvey", 170);
    public static final f LandingPageProProductCBP = new f("LandingPageProProductCBP", 171);
    public static final f TrialLandingPageProProductCBP = new f("TrialLandingPageProProductCBP", 172);
    public static final f TrialSelectionPageProCBP = new f("TrialSelectionPageProCBP", 173);
    public static final f SelectionPageProProductCBP = new f("SelectionPageProProductCBP", 174);
    public static final f BookingPageProProductCBP = new f("BookingPageProProductCBP", 175);
    public static final f TrialBookingPageProCBP = new f("TrialBookingPageProCBP", 176);
    public static final f BookingSuccessPageCBP = new f("BookingSuccessPageCBP", 177);

    private static final /* synthetic */ f[] $values() {
        return new f[]{None, Homepage, HomepageCategory, HomeBrowse, HomeSearch, LocationMain, ResultsBrowse, ResultsSearch, RefineCategory, RefineLocationMain, RefineMain, RefineCompact, SavedSearches, C2BSearchLocation, C2BRegionNotSupported, C2BLeadContactForm, PostAdImages, PostAdCategory, EditAdCategory, PostAdAI, MyAdsMain, OrderOptions, VIP, sVIP, MessageCenter, AdConversation, Watchlist, ResultsSeller, VIPGallery, VIPVideo, Login, AccountTypeForm, AccessibilityStatement, AccountType, OrderOptionDetails, Other, MapVIPGallery, LegalInfo, EditAdForm, EditAdImages, EditAdPreview, EditAdContactForm, EditAdContact, EditAdFeatures, PostAdForm, PostAdPreview, PostAdContactForm, PostAdContact, PostAdFeatures, PostAdPreviewGallery, UserRegistration, UserRegistrationForm, UserRegistrationSuccess, UserRegistrationFailure, PasswordChange, PasswordReset, RefinePrice, FollowUser, PushNotification, AppPermissions, Rate, RateFeedback, RatePublic, DeveloperOptions, Email, Consent, GDPRBanner, AuthenticationSelection, PasswordForgotten, PasswordForgottenSuccess, PasswordResetInfo, PasswordChangeRequired, SoldSuccess, NotificationCenter, Exit, SafePaymentInfo, RequestPayment, AcceptPayment, AcceptedPayment, AcceptedPaymentLoading, PushOptInOverlay, KYCStep1, KYCStep2, KYCStep3, KYCStep4, KYCLoading, KYCUpdate, KYCBottomSheetInfo, KYCVerificationSuccess, KycInfo, KycForm, DisputeInfo, DisputeCenterTimelineGallery, RefundInfo, SEPADetails, ReportConversation, ReportConversationInfo, ReportConversationDone, CameraPage, PaymentStatusDisplay, PaymentIntro, ReportAd, ReportAdInfo, ReportAdDone, AddressBook, EnterDeliveryAddress, SelectReturnAddress, PhoneVerificationPreScreen, PhoneVerificationPreFlow, PhoneVerificationStep1, PhoneVerificationStep2, ShowQrCode, BuyNowIntroP1, BuyNowIntroP2, BuyNowIntroP3, BuyNowIntroP4, Lite2fa, Lite2faLoginDenied, Lite2faLoginConfirmed, Lite2faNewDeviceDetectedUserPrompt, PromoEngineInterstitial, BuyNowOverview, UserSurveyFlow, TnsWarningChatPopupShow, ComposeMessage, SubscriptionPackageInfo, DeleteAccount, PROProductLandingPage, PROBookingFormStep1, PROBookingFormStep2, PROBookingFormStep3, PROBookingFormSuccess, PROUpgradeSuccess, PROUpgradeStep1, PaymentSettings, ArticlePage, Article, PriceCalculatorForm, PriceCalculatorC2BForm, PriceCalculatorC2BSuccess, TrxOverview, VisibilityFeatureModal, AdExtensionCart, RealEstateBooking, AdDetailPage, ShoppingCart, AvailabilityRadiusSelection, SearchEntryMask, AdComparison, AdComparisonGallery, ProjectPage, BusinessPortal, UnitPage, UserTargeting, AdFreeSubscriptionLanding, AdFreeSubscription, LoginBlockedUser, LoginMarkedForDeletion, SimilarAds, LegalInformationSettings, AdyenCheckoutFailed, AdyenCheckoutSuccess, ProductSafety, PostAdVisBundle, PostAdStripePayment, ProductManufacturer, ProductManufacturerCreate, ProductManufacturerEdit, ProductWarnings, PROBookingTrial, ViewItemPageSellerSurvey, LandingPageProProductCBP, TrialLandingPageProProductCBP, TrialSelectionPageProCBP, SelectionPageProProductCBP, BookingPageProProductCBP, TrialBookingPageProCBP, BookingSuccessPageCBP};
    }

    static {
        f[] fVarArr$values = $values();
        $VALUES = fVarArr$values;
        $ENTRIES = g0.d(fVarArr$values);
    }

    private f(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }
}
