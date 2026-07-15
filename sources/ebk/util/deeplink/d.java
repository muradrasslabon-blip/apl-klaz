package ebk.util.deeplink;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final c Companion;
    private final String rawValue;
    public static final d UNKNOWN = new d("UNKNOWN", 0, "");
    public static final d DEEPLINK_SCHEME_EBK = new d("DEEPLINK_SCHEME_EBK", 1, "ebayk");
    public static final d DEEPLINK_SCHEME_EBK_VIP = new d("DEEPLINK_SCHEME_EBK_VIP", 2, "ebayk-vip");
    public static final d DEEPLINK_SCHEME_EBK_SRP = new d("DEEPLINK_SCHEME_EBK_SRP", 3, "ebayk-srp");
    public static final d DEEPLINK_SCHEME_EBK_AAD = new d("DEEPLINK_SCHEME_EBK_AAD", 4, "aadebayk");
    public static final d DEEPLINK_HOST_AD = new d("DEEPLINK_HOST_AD", 5, "anzeigen");
    public static final d ACTION_VIP = new d("ACTION_VIP", 6, "s-anzeige");
    public static final d ACTION_MY_ADS_HTML = new d("ACTION_MY_ADS_HTML", 7, "m-meine-anzeigen.html");
    public static final d ACTION_MY_ADS = new d("ACTION_MY_ADS", 8, "m-meine-anzeigen");
    public static final d ACTION_DENY_LOGIN_HTML = new d("ACTION_DENY_LOGIN_HTML", 9, "m-login-ablehnen.html");
    public static final d ACTION_DENY_LOGIN = new d("ACTION_DENY_LOGIN", 10, "m-login-ablehnen");
    public static final d ACTION_CONFIRM_LOGIN_HTML = new d("ACTION_CONFIRM_LOGIN_HTML", 11, "m-login-bestaetigen.html");
    public static final d ACTION_CONFIRM_LOGIN = new d("ACTION_CONFIRM_LOGIN", 12, "m-login-bestaetigen");
    public static final d ACTION_BOOK_HTML = new d("ACTION_BOOK_HTML", 13, "m-bestellung-aufnehmen.html");
    public static final d ACTION_BOOK = new d("ACTION_BOOK", 14, "m-bestellung-aufnehmen");
    public static final d ACTION_EDIT = new d("ACTION_EDIT", 15, "p-anzeige-bearbeiten");
    public static final d ACTION_EDIT_HTML = new d("ACTION_EDIT_HTML", 16, "p-anzeige-bearbeiten.html");
    public static final d ACTION_POST = new d("ACTION_POST", 17, "p-anzeige-aufgeben");
    public static final d ACTION_POST_HTML = new d("ACTION_POST_HTML", 18, "p-anzeige-aufgeben.html");
    public static final d ACTION_POST_HTML_2 = new d("ACTION_POST_HTML_2", 19, "p-anzeige-aufgeben-schritt2.html");
    public static final d ACTION_OTHER_ADS = new d("ACTION_OTHER_ADS", 20, "s-bestandsliste");
    public static final d ACTION_OTHER_ADS_HTML = new d("ACTION_OTHER_ADS_HTML", 21, "s-bestandsliste.html");
    public static final d ACTION_SRP = new d("ACTION_SRP", 22, "s-anzeigen");
    public static final d ACTION_RETI_C2B = new d("ACTION_RETI_C2B", 23, "maklerempfehlung");
    public static final d ACTION_STORE = new d("ACTION_STORE", 24, "pro");
    public static final d ACTION_ACTIVATE_USER = new d("ACTION_ACTIVATE_USER", 25, "m-benutzer-aktivieren");
    public static final d ACTION_VERIFY_USER = new d("ACTION_VERIFY_USER", 26, "m-benutzer-verifizieren");
    public static final d ACTION_CONVERSATION = new d("ACTION_CONVERSATION", 27, "m-nachrichten.html");
    public static final d ACTION_VERIFICATION = new d("ACTION_VERIFICATION", 28, "m-verifikation");
    public static final d ACTION_FORGOT_PASSWORD = new d("ACTION_FORGOT_PASSWORD", 29, "m-passwort-vergessen.html");
    public static final d ACTION_PASSWORD_RESET = new d("ACTION_PASSWORD_RESET", 30, "m-passwort-erneuern.html");
    public static final d ACTION_REGISTRATION = new d("ACTION_REGISTRATION", 31, "m-benutzer-anmeldung.html");
    public static final d ACTION_SETTINGS = new d("ACTION_SETTINGS", 32, "m-einstellungen.html");
    public static final d ACTION_PROMO_INTERSTITIAL = new d("ACTION_PROMO_INTERSTITIAL", 33, "m-gutschein.html");
    public static final d ACTION_PLP = new d("ACTION_PLP", 34, "m-pro");
    public static final d ACTION_OFF_BOARDING_ARTICLE = new d("ACTION_OFF_BOARDING_ARTICLE", 35, "m-offboarding-artikel");
    public static final d ACTION_PAYMENT_PROTECTION_SHEET = new d("ACTION_PAYMENT_PROTECTION_SHEET", 36, "m-unser-kauferschutz");
    public static final d ACTION_EDIT_DRAFT = new d("ACTION_EDIT_DRAFT", 37, "entwurf");
    public static final d ACTION_WATCHLIST = new d("ACTION_WATCHLIST", 38, "m-merkliste");
    public static final d ACTION_WATCHLIST_HTML = new d("ACTION_WATCHLIST_HTML", 39, "m-merkliste.html");
    public static final d ACTION_SAVED_SEARCHES = new d("ACTION_SAVED_SEARCHES", 40, "m-meine-suchen");
    public static final d ACTION_SAVED_SEARCHES_HTML = new d("ACTION_SAVED_SEARCHES_HTML", 41, "m-meine-suchen.html");
    public static final d ACTION_SAVED_SEARCH_RESULTS = new d("ACTION_SAVED_SEARCH_RESULTS", 42, "m-suche-verwenden");
    public static final d ACTION_SAVED_SEARCH_RESULTS_HTML = new d("ACTION_SAVED_SEARCH_RESULTS_HTML", 43, "m-suche-verwenden.html");
    public static final d ACTION_FOLLOWED_USERS = new d("ACTION_FOLLOWED_USERS", 44, "m-meine-nutzer");
    public static final d ACTION_FOLLOWED_USERS_HTML = new d("ACTION_FOLLOWED_USERS_HTML", 45, "m-meine-nutzer.html");
    public static final d ACTION_LOGIN = new d("ACTION_LOGIN", 46, "m-einloggen");
    public static final d ACTION_LOGIN_HTML = new d("ACTION_LOGIN_HTML", 47, "m-einloggen.html");
    public static final d ACTION_DISPUTE_RESOLUTION_CENTER = new d("ACTION_DISPUTE_RESOLUTION_CENTER", 48, "loesungscenter.html");
    public static final d ACTION_CHECKOUT_COMPLETE = new d("ACTION_CHECKOUT_COMPLETE", 49, "checkout");

    private static final /* synthetic */ d[] $values() {
        return new d[]{UNKNOWN, DEEPLINK_SCHEME_EBK, DEEPLINK_SCHEME_EBK_VIP, DEEPLINK_SCHEME_EBK_SRP, DEEPLINK_SCHEME_EBK_AAD, DEEPLINK_HOST_AD, ACTION_VIP, ACTION_MY_ADS_HTML, ACTION_MY_ADS, ACTION_DENY_LOGIN_HTML, ACTION_DENY_LOGIN, ACTION_CONFIRM_LOGIN_HTML, ACTION_CONFIRM_LOGIN, ACTION_BOOK_HTML, ACTION_BOOK, ACTION_EDIT, ACTION_EDIT_HTML, ACTION_POST, ACTION_POST_HTML, ACTION_POST_HTML_2, ACTION_OTHER_ADS, ACTION_OTHER_ADS_HTML, ACTION_SRP, ACTION_RETI_C2B, ACTION_STORE, ACTION_ACTIVATE_USER, ACTION_VERIFY_USER, ACTION_CONVERSATION, ACTION_VERIFICATION, ACTION_FORGOT_PASSWORD, ACTION_PASSWORD_RESET, ACTION_REGISTRATION, ACTION_SETTINGS, ACTION_PROMO_INTERSTITIAL, ACTION_PLP, ACTION_OFF_BOARDING_ARTICLE, ACTION_PAYMENT_PROTECTION_SHEET, ACTION_EDIT_DRAFT, ACTION_WATCHLIST, ACTION_WATCHLIST_HTML, ACTION_SAVED_SEARCHES, ACTION_SAVED_SEARCHES_HTML, ACTION_SAVED_SEARCH_RESULTS, ACTION_SAVED_SEARCH_RESULTS_HTML, ACTION_FOLLOWED_USERS, ACTION_FOLLOWED_USERS_HTML, ACTION_LOGIN, ACTION_LOGIN_HTML, ACTION_DISPUTE_RESOLUTION_CENTER, ACTION_CHECKOUT_COMPLETE};
    }

    static {
        d[] dVarArr$values = $values();
        $VALUES = dVarArr$values;
        $ENTRIES = g0.d(dVarArr$values);
        Companion = new c();
    }

    private d(String str, int i, String str2) {
        this.rawValue = str2;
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

    public final String getRawValue() {
        return this.rawValue;
    }
}
