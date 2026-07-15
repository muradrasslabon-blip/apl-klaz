package ebk;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ i[] $VALUES;
    public static final i ARTICLE_DHL_PROMO;
    public static final i ARTICLE_EARTH_DAY;
    public static final i AUTHENTICATION_BLOCKED_EMAIL;
    public static final i AUTHENTICATION_BREACHED_PASSWORD;
    public static final i AUTHENTICATION_COMPROMISED_PASSWORDS;
    public static final i AUTHENTICATION_FORGOT_PASSWORD;
    public static final i AUTHENTICATION_HELP_USER_BLOCKED;
    public static final i AUTHENTICATION_HINT_AUTO_CATEGORY;
    public static final i AUTHENTICATION_HINT_IMPRINT;
    public static final i AUTHENTICATION_HINT_REAL_ESTATE_CATEGORY;
    public static final i AUTHENTICATION_REVOKE_ACCOUNT_DELETION;
    public static final i AUTHENTICATION_SUSPICIOUS_LOGIN;
    public static final i AVAILABILITY_RADIUS_INFO_URL;
    public static final h Companion;
    public static final i INSERTION_FEE_COMMERCIAL_USER_URL;
    public static final i INSERTION_FEE_PRIVATE_USER_URL;
    public static final i KYC_BANK_AND_PHONE_AGB_ADYEN;
    public static final i KYC_BANK_AND_PHONE_DATA_SAFETY_ADYEN;
    public static final i KYC_BANK_AND_PHONE_DATA_SAFETY_OPP;
    public static final i KYC_MORE_INFO_PAGE;
    public static final i PAYMENT_BUYER_INFO;
    public static final i PAYMENT_DHL_SAFETY;
    public static final i PAYMENT_DHL_TERMS;
    public static final i PAYMENT_DISPUTE_FAQ;
    public static final i PAYMENT_DISPUTE_FAQ_BUYER;
    public static final i PAYMENT_DISPUTE_FAQ_SELLER;
    public static final i PAYMENT_FRAUD_PREVENTING_INFO;
    public static final i PAYMENT_HELP_CENTER_CANCEL_TRANSACTION;
    public static final i PAYMENT_HELP_CENTER_FREE_SHIPPING;
    public static final i PAYMENT_HERMES_SAFETY;
    public static final i PAYMENT_HERMES_TERMS;
    public static final i PAYMENT_OPP_HELP_CENTER;
    public static final i PAYMENT_SELLER_INFO;
    public static final i PAYMENT_URL_AGB;
    public static final i PAYMENT_URL_BUY_NOW_BUYER_MORE_INFO_URL;
    public static final i PAYMENT_URL_BUY_NOW_SELLER_CONFIRMATION_MORE_INFO;
    public static final i PAYMENT_URL_DATA_POLICY;
    public static final i PAYMENT_URL_OPP_AGB;
    public static final i PAYMENT_URL_OPP_DATA_POLICY;
    public static final i PAYMENT_URL_OPP_TERMS;
    public static final i PLP_CARS;
    public static final i PLP_HELP;
    public static final i PLP_REAL_ESTATE;
    public static final i PLP_REQUEST;
    public static final i PLP_VOLUME_MORE_INFO;
    public static final i POST_IMMO_TIPS;
    public static final i PRO_BADGE_INFO_PAGE;
    public static final i PRO_INFO_PAGE;
    public static final i PRO_QUOTA_RE_AUTO;
    public static final i REGISTRATION;
    public static final i RETURNS_CONDITION_HELP_URL;
    public static final i SEARCH_TOP_ADS_INFO;
    public static final i SELLER_AD_DELETION_SURVEY_COMMERCIAL_URL;
    public static final i SELLER_AD_DELETION_SURVEY_PRIVATE_URL;
    public static final i TRANSACTION_OVERVIEW_BOTTOM_SHEET_LINK;
    public static final i URL_SECURE_PAYMENT;
    public static final i URL_SECURE_PAYMENT_INFO;
    public static final i URL_SENSITIVE_INFO_SECURITY_INFORMATION;
    public static final i URL_TESTING_TIME_FOR_PRO;
    public static final i URL_TESTING_TIME_FOR_RE;
    public static final i URL_USER_FRIENDLINESS_HELP;
    public static final i URL_USER_PROFILE_HELP;
    public static final i URL_USER_RATING_HELP;
    public static final i URL_USER_RELIABILITY_HELP;
    public static final i URL_USER_SUSTAINABILITY_HELP;
    public static final i USER_TARGETING_SET_COMPANY_PAGE;
    public static final i USER_TARGETING_USAGE_CONDITIONS;
    private final String url;
    public static final i UNKNOWN = new i("UNKNOWN", 0, "");
    public static final i HELP_CENTER = new i("HELP_CENTER", 1, "https://themen.kleinanzeigen.de/hilfe/?device=android");
    public static final i HELP_CENTER_FOR_PRO = new i("HELP_CENTER_FOR_PRO", 2, "https://themen.kleinanzeigen.de/hilfe-gewerblich/pro-fuer-unternehmen/?device=android");
    public static final i HELP_CENTER_FOR_RE = new i("HELP_CENTER_FOR_RE", 3, "https://themen.kleinanzeigen.de/hilfe-gewerblich/immobilien/?device=android");
    public static final i IMPRINT = new i("IMPRINT", 4, "https://www.kleinanzeigen.de/impressum.html");
    public static final i CAREER_SITE = new i("CAREER_SITE", 5, "https://themen.kleinanzeigen.de/careers/");
    public static final i ACCESSIBILITY_STATEMENT = new i("ACCESSIBILITY_STATEMENT", 6, "https://themen.kleinanzeigen.de/erklaerung-zur-barrierefreiheit/");
    public static final i AI_LEGAL_NOTICE = new i("AI_LEGAL_NOTICE", 7, "https://themen.kleinanzeigen.de/rechtliche-hinweise-zur-verwendung-von-ki/");
    public static final i PRIVACY = new i("PRIVACY", 8, "https://themen.kleinanzeigen.de/datenschutzerklaerung/");
    public static final i COOKIE_POLICY = new i("COOKIE_POLICY", 9, "https://themen.kleinanzeigen.de/cookieverwendung/");
    public static final i TERMS = new i("TERMS", 10, "https://themen.kleinanzeigen.de/nutzungsbedingungen/");
    public static final i IMPRINT_INFO = new i("IMPRINT_INFO", 11, "https://themen.kleinanzeigen.de/hilfe-gewerblich/gewerbe/pflichten/");
    public static final i IMPRINT_FAQ = new i("IMPRINT_FAQ", 12, "https://themen.kleinanzeigen.de/hilfe-gewerblich/gewerbe/rechtliche-angaben/");
    public static final i CUSTOMER_SUPPORT_HELP_CENTER = new i("CUSTOMER_SUPPORT_HELP_CENTER", 13, "https://themen.kleinanzeigen.de/hilfe-gewerblich/");

    private static final /* synthetic */ i[] $values() {
        return new i[]{UNKNOWN, HELP_CENTER, HELP_CENTER_FOR_PRO, HELP_CENTER_FOR_RE, IMPRINT, CAREER_SITE, ACCESSIBILITY_STATEMENT, AI_LEGAL_NOTICE, PRIVACY, COOKIE_POLICY, TERMS, IMPRINT_INFO, IMPRINT_FAQ, CUSTOMER_SUPPORT_HELP_CENTER, PRO_INFO_PAGE, PRO_BADGE_INFO_PAGE, REGISTRATION, AUTHENTICATION_HELP_USER_BLOCKED, AUTHENTICATION_REVOKE_ACCOUNT_DELETION, AUTHENTICATION_BREACHED_PASSWORD, AUTHENTICATION_SUSPICIOUS_LOGIN, AUTHENTICATION_FORGOT_PASSWORD, AUTHENTICATION_BLOCKED_EMAIL, AUTHENTICATION_HINT_REAL_ESTATE_CATEGORY, AUTHENTICATION_HINT_AUTO_CATEGORY, AUTHENTICATION_HINT_IMPRINT, URL_USER_RATING_HELP, URL_USER_FRIENDLINESS_HELP, URL_USER_SUSTAINABILITY_HELP, URL_USER_RELIABILITY_HELP, URL_USER_PROFILE_HELP, URL_SECURE_PAYMENT_INFO, URL_SENSITIVE_INFO_SECURITY_INFORMATION, URL_TESTING_TIME_FOR_PRO, URL_TESTING_TIME_FOR_RE, URL_SECURE_PAYMENT, PAYMENT_URL_OPP_AGB, PAYMENT_URL_OPP_DATA_POLICY, PAYMENT_URL_AGB, PAYMENT_URL_DATA_POLICY, PAYMENT_URL_OPP_TERMS, PAYMENT_BUYER_INFO, PAYMENT_SELLER_INFO, PAYMENT_OPP_HELP_CENTER, PAYMENT_DISPUTE_FAQ, PAYMENT_HELP_CENTER_CANCEL_TRANSACTION, PAYMENT_HELP_CENTER_FREE_SHIPPING, PAYMENT_HERMES_TERMS, PAYMENT_HERMES_SAFETY, PAYMENT_DHL_TERMS, PAYMENT_DHL_SAFETY, AUTHENTICATION_COMPROMISED_PASSWORDS, KYC_BANK_AND_PHONE_DATA_SAFETY_OPP, KYC_BANK_AND_PHONE_AGB_ADYEN, KYC_BANK_AND_PHONE_DATA_SAFETY_ADYEN, PLP_VOLUME_MORE_INFO, PLP_HELP, PLP_REAL_ESTATE, PLP_CARS, PLP_REQUEST, ARTICLE_EARTH_DAY, ARTICLE_DHL_PROMO, POST_IMMO_TIPS, PAYMENT_URL_BUY_NOW_SELLER_CONFIRMATION_MORE_INFO, PAYMENT_URL_BUY_NOW_BUYER_MORE_INFO_URL, TRANSACTION_OVERVIEW_BOTTOM_SHEET_LINK, PAYMENT_FRAUD_PREVENTING_INFO, SEARCH_TOP_ADS_INFO, SELLER_AD_DELETION_SURVEY_PRIVATE_URL, SELLER_AD_DELETION_SURVEY_COMMERCIAL_URL, AVAILABILITY_RADIUS_INFO_URL, INSERTION_FEE_PRIVATE_USER_URL, INSERTION_FEE_COMMERCIAL_USER_URL, RETURNS_CONDITION_HELP_URL, USER_TARGETING_SET_COMPANY_PAGE, USER_TARGETING_USAGE_CONDITIONS, KYC_MORE_INFO_PAGE, PAYMENT_DISPUTE_FAQ_SELLER, PAYMENT_DISPUTE_FAQ_BUYER, PRO_QUOTA_RE_AUTO};
    }

    static {
        PRO_INFO_PAGE = new i("PRO_INFO_PAGE", 14, ebk.data.a.a == a.SANDBOX ? "https://desktop.corp.pre.k-cloud.io/m-pro/info.html" : "https://www.kleinanzeigen.de/m-pro/info.html");
        PRO_BADGE_INFO_PAGE = new i("PRO_BADGE_INFO_PAGE", 15, "https://hilfe-gewerblich.kleinanzeigen.de/artikel/verkaufslabels");
        REGISTRATION = new i("REGISTRATION", 16, "https://kleinanzeigen.de/anzeigen/m-benutzer-anmeldung-inapp.html?appType=ANDROID_PHONE");
        AUTHENTICATION_HELP_USER_BLOCKED = new i("AUTHENTICATION_HELP_USER_BLOCKED", 17, "https://themen.kleinanzeigen.de/hilfe/nutzerkonto/geblockteruser/");
        AUTHENTICATION_REVOKE_ACCOUNT_DELETION = new i("AUTHENTICATION_REVOKE_ACCOUNT_DELETION", 18, "https://hilfe.kleinanzeigen.de/hc/de/requests/new?tf_17041906686364=l2_ko_daten_und_datenschutz&tf_17084858173340=l3_ko_datenschutz_kontol%C3%B6schung_widerrufen&ticket_form_id=17084842529436");
        AUTHENTICATION_BREACHED_PASSWORD = new i("AUTHENTICATION_BREACHED_PASSWORD", 19, "https://themen.kleinanzeigen.de/hilfe/sicherheitshinweise/warum-wird-mein-passwort-gepruft");
        AUTHENTICATION_SUSPICIOUS_LOGIN = new i("AUTHENTICATION_SUSPICIOUS_LOGIN", 20, "https://themen.kleinanzeigen.de/hilfe/sicherheitshinweise/privateDaten/");
        AUTHENTICATION_FORGOT_PASSWORD = new i("AUTHENTICATION_FORGOT_PASSWORD", 21, "https://themen.kleinanzeigen.de/hilfe/nutzerkonto/passwort-vergessen/?device=android");
        AUTHENTICATION_BLOCKED_EMAIL = new i("AUTHENTICATION_BLOCKED_EMAIL", 22, "https://themen.kleinanzeigen.de/policy/");
        AUTHENTICATION_HINT_REAL_ESTATE_CATEGORY = new i("AUTHENTICATION_HINT_REAL_ESTATE_CATEGORY", 23, "https://themen.kleinanzeigen.de/hilfe-gewerblich/immobilien/einstellgebuehrenimmobilien/");
        AUTHENTICATION_HINT_AUTO_CATEGORY = new i("AUTHENTICATION_HINT_AUTO_CATEGORY", 24, "https://themen.kleinanzeigen.de/hilfe-gewerblich/autos/einstellgebuehren-autos/");
        AUTHENTICATION_HINT_IMPRINT = new i("AUTHENTICATION_HINT_IMPRINT", 25, "https://themen.kleinanzeigen.de/hilfe-gewerblich/gewerbe/rechtliche-angaben/");
        URL_USER_RATING_HELP = new i("URL_USER_RATING_HELP", 26, "https://themen.kleinanzeigen.de/hilfe/nutzerkonto/nutzerbewertung-android/?device=android");
        URL_USER_FRIENDLINESS_HELP = new i("URL_USER_FRIENDLINESS_HELP", 27, "https://themen.kleinanzeigen.de/hilfe/nutzerkonto/freundlichkeits-abzeichen/?device=android");
        URL_USER_SUSTAINABILITY_HELP = new i("URL_USER_SUSTAINABILITY_HELP", 28, "https://themen.kleinanzeigen.de/hilfe/nutzerkonto/nachhaltigkeits-abzeichen/?device=android");
        URL_USER_RELIABILITY_HELP = new i("URL_USER_RELIABILITY_HELP", 29, "https://themen.kleinanzeigen.de/hilfe/nutzerkonto/zuverlaessigkeits-abzeichen/?device=android");
        URL_USER_PROFILE_HELP = new i("URL_USER_PROFILE_HELP", 30, "https://themen.kleinanzeigen.de/hilfe/nutzerkonto/userprofile/?device=android");
        URL_SECURE_PAYMENT_INFO = new i("URL_SECURE_PAYMENT_INFO", 31, "https://themen.kleinanzeigen.de/hilfe/sicher-bezahlen/was-ist-sicher-bezahlen/?device=android");
        URL_SENSITIVE_INFO_SECURITY_INFORMATION = new i("URL_SENSITIVE_INFO_SECURITY_INFORMATION", 32, "https://themen.kleinanzeigen.de/hilfe/deine-anzeigen/Telefon/");
        URL_TESTING_TIME_FOR_PRO = new i("URL_TESTING_TIME_FOR_PRO", 33, "https://www.testingtime.com/pool/kleinanzeigen/?referred=androidhelp");
        URL_TESTING_TIME_FOR_RE = new i("URL_TESTING_TIME_FOR_RE", 34, "https://www.testingtime.com/pool/kleinanzeigen/?referred=androidhelp_re");
        URL_SECURE_PAYMENT = new i("URL_SECURE_PAYMENT", 35, "https://themen.kleinanzeigen.de/sicher-bezahlen/");
        PAYMENT_URL_OPP_AGB = new i("PAYMENT_URL_OPP_AGB", 36, "https://onlinepaymentplatform.com/terms-and-conditions/ebay-kleinanzeigen.html");
        PAYMENT_URL_OPP_DATA_POLICY = new i("PAYMENT_URL_OPP_DATA_POLICY", 37, "https://onlinepaymentplatform.com/terms-and-conditions/ebay-kleinanzeigen.html#datenschutz");
        PAYMENT_URL_AGB = new i("PAYMENT_URL_AGB", 38, "https://www.kleinanzeigen.de/bezahlfunktion-nutzungsbedingungen");
        PAYMENT_URL_DATA_POLICY = new i("PAYMENT_URL_DATA_POLICY", 39, "https://themen.kleinanzeigen.de/bezahlfunktionen-zahlungsdienstleister");
        PAYMENT_URL_OPP_TERMS = new i("PAYMENT_URL_OPP_TERMS", 40, "https://onlinepaymentplatform.com/de/bedingungen-richtlinien/nutzungsbedingungen-kleinanzeigen");
        PAYMENT_BUYER_INFO = new i("PAYMENT_BUYER_INFO", 41, "https://themen.kleinanzeigen.de/sicher-bezahlen/kaeuferschutz/");
        PAYMENT_SELLER_INFO = new i("PAYMENT_SELLER_INFO", 42, "https://themen.kleinanzeigen.de/sicher-bezahlen/verkaeuferschutz/");
        PAYMENT_OPP_HELP_CENTER = new i("PAYMENT_OPP_HELP_CENTER", 43, "https://onlinepaymentplatform.com/de/support/ebay-kleinanzeigen");
        PAYMENT_DISPUTE_FAQ = new i("PAYMENT_DISPUTE_FAQ", 44, "https://themen.kleinanzeigen.de/hilfe/sicher-bezahlen/");
        PAYMENT_HELP_CENTER_CANCEL_TRANSACTION = new i("PAYMENT_HELP_CENTER_CANCEL_TRANSACTION", 45, "https://hilfe.kleinanzeigen.de/hc/de/articles/17214134304796-Wie-kann-ich-eine-Transaktion-abbrechen");
        PAYMENT_HELP_CENTER_FREE_SHIPPING = new i("PAYMENT_HELP_CENTER_FREE_SHIPPING", 46, "https://hilfe.kleinanzeigen.de/hc/de/articles/17145033839132-Wie-funktioniert-die-Aktion-kostenloser-Versand-mit-DHL-oder-Hermes");
        PAYMENT_HERMES_TERMS = new i("PAYMENT_HERMES_TERMS", 47, "https://www.myhermes.de/agb");
        PAYMENT_HERMES_SAFETY = new i("PAYMENT_HERMES_SAFETY", 48, "https://marketplaces.hermesworld.com/datenschutz");
        PAYMENT_DHL_TERMS = new i("PAYMENT_DHL_TERMS", 49, "https://www.dhl.de/agb-de/online-frankierung");
        PAYMENT_DHL_SAFETY = new i("PAYMENT_DHL_SAFETY", 50, "https://www.dhl.de/de/toolbar/footer/datenschutz.html");
        AUTHENTICATION_COMPROMISED_PASSWORDS = new i("AUTHENTICATION_COMPROMISED_PASSWORDS", 51, "https://themen.kleinanzeigen.de/hilfe/sicherheitshinweise/warum-wird-mein-passwort-gepruft");
        KYC_BANK_AND_PHONE_DATA_SAFETY_OPP = new i("KYC_BANK_AND_PHONE_DATA_SAFETY_OPP", 52, "https://themen.kleinanzeigen.de/hilfe/sicher-bezahlen/sicher-bezahlen-wie-erhalte-ich-mein-geld-als-verk/?device=android#Geldeingang");
        KYC_BANK_AND_PHONE_AGB_ADYEN = new i("KYC_BANK_AND_PHONE_AGB_ADYEN", 53, "https://www.kleinanzeigen.de/bezahlfunktion-bedingungen");
        KYC_BANK_AND_PHONE_DATA_SAFETY_ADYEN = new i("KYC_BANK_AND_PHONE_DATA_SAFETY_ADYEN", 54, "https://www.kleinanzeigen.de/datenschutz-zahlungsdienstleister");
        PLP_VOLUME_MORE_INFO = new i("PLP_VOLUME_MORE_INFO", 55, "https://themen.kleinanzeigen.de/hilfe-gewerblich/pro-fuer-unternehmen/PRO-Zaehlweise-bei-Anzeigenaufgabe/");
        PLP_HELP = new i("PLP_HELP", 56, "https://themen.kleinanzeigen.de/hilfe-gewerblich/pro-fuer-unternehmen/");
        PLP_REAL_ESTATE = new i("PLP_REAL_ESTATE", 57, "https://themen.kleinanzeigen.de/immobilienprofis/");
        PLP_CARS = new i("PLP_CARS", 58, "https://themen.kleinanzeigen.de/hilfe-gewerblich/autos/pakete-autos/");
        PLP_REQUEST = new i("PLP_REQUEST", 59, "https://themen.kleinanzeigen.de/kontaktformular-pro/?ic_campaign=pro_acquisition&ic_placement=android_plp_w2l_cta&ic_content=ka_osmarketing");
        ARTICLE_EARTH_DAY = new i("ARTICLE_EARTH_DAY", 60, "https://gemeinsam-fuers-klima.com/");
        ARTICLE_DHL_PROMO = new i("ARTICLE_DHL_PROMO", 61, "https://www.kleinanzeigen.de/s-paketdienst:dhl");
        POST_IMMO_TIPS = new i("POST_IMMO_TIPS", 62, "https://themen.kleinanzeigen.de/immobilie-inserieren/");
        PAYMENT_URL_BUY_NOW_SELLER_CONFIRMATION_MORE_INFO = new i("PAYMENT_URL_BUY_NOW_SELLER_CONFIRMATION_MORE_INFO", 63, "https://themen.kleinanzeigen.de/hilfe/sicher-bezahlen/sicher-bezahlen-wie-erhalte-ich-mein-geld-als-verk/");
        PAYMENT_URL_BUY_NOW_BUYER_MORE_INFO_URL = new i("PAYMENT_URL_BUY_NOW_BUYER_MORE_INFO_URL", 64, "https://themen.kleinanzeigen.de/hilfe/sicher-bezahlen/was-ist-sicher-bezahlen/");
        TRANSACTION_OVERVIEW_BOTTOM_SHEET_LINK = new i("TRANSACTION_OVERVIEW_BOTTOM_SHEET_LINK", 65, "https://themen.kleinanzeigen.de/hilfe/Allgemein/DAC7/");
        PAYMENT_FRAUD_PREVENTING_INFO = new i("PAYMENT_FRAUD_PREVENTING_INFO", 66, "https://themen.kleinanzeigen.de/sicherheitshinweise/");
        SEARCH_TOP_ADS_INFO = new i("SEARCH_TOP_ADS_INFO", 67, "https://themen.kleinanzeigen.de/hilfe/anzeigen-hervorheben/topanzeige/");
        SELLER_AD_DELETION_SURVEY_PRIVATE_URL = new i("SELLER_AD_DELETION_SURVEY_PRIVATE_URL", 68, "https://git-survey.com/locpr/");
        SELLER_AD_DELETION_SURVEY_COMMERCIAL_URL = new i("SELLER_AD_DELETION_SURVEY_COMMERCIAL_URL", 69, "https://git-survey.com/locgw/");
        AVAILABILITY_RADIUS_INFO_URL = new i("AVAILABILITY_RADIUS_INFO_URL", 70, "https://hilfe.kleinanzeigen.de/hc/de/articles/17965085999772-Warum-sehe-ich-Anzeigen-ausserhalb-meiner-Umkreissuche");
        INSERTION_FEE_PRIVATE_USER_URL = new i("INSERTION_FEE_PRIVATE_USER_URL", 71, "https://hilfe.kleinanzeigen.de/hc/de/articles/17087642921628-Geb%C3%BChren-bei-Kleinanzeigen");
        INSERTION_FEE_COMMERCIAL_USER_URL = new i("INSERTION_FEE_COMMERCIAL_USER_URL", 72, "https://themen.kleinanzeigen.de/hilfe-gewerblich/gewerbe/gebuehrengewerbliche/");
        RETURNS_CONDITION_HELP_URL = new i("RETURNS_CONDITION_HELP_URL", 73, "https://themen.kleinanzeigen.de");
        USER_TARGETING_SET_COMPANY_PAGE = new i("USER_TARGETING_SET_COMPANY_PAGE", 74, " https://hilfe-gewerblich.kleinanzeigen.de/artikel/pro-follower-ansprache");
        USER_TARGETING_USAGE_CONDITIONS = new i("USER_TARGETING_USAGE_CONDITIONS", 75, "https://themen.kleinanzeigen.de/nutzungsbedingungen");
        KYC_MORE_INFO_PAGE = new i("KYC_MORE_INFO_PAGE", 76, "https://themen.kleinanzeigen.de/sicher-bezahlen/?utm_source=google&utm_medium=organic&utm_campaign=themen");
        PAYMENT_DISPUTE_FAQ_SELLER = new i("PAYMENT_DISPUTE_FAQ_SELLER", 77, "https://hilfe.kleinanzeigen.de/hc/de/categories/17007052627356-Verkaufen-mit-Sicher-bezahlen");
        PAYMENT_DISPUTE_FAQ_BUYER = new i("PAYMENT_DISPUTE_FAQ_BUYER", 78, "https://hilfe.kleinanzeigen.de/hc/de/categories/17007034037148-Kaufen-mit-Sicher-bezahlen");
        PRO_QUOTA_RE_AUTO = new i("PRO_QUOTA_RE_AUTO", 79, "https://hilfe-gewerblich.kleinanzeigen.de/artikel/Immobilien-Autos");
        i[] iVarArr$values = $values();
        $VALUES = iVarArr$values;
        $ENTRIES = g0.d(iVarArr$values);
        Companion = new h();
    }

    private i(String str, int i, String str2) {
        this.url = str2;
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) $VALUES.clone();
    }

    public final String getUrl() {
        return this.url;
    }
}
