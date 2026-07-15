package ebk.ui.common.compose;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ i[] $VALUES;
    public static final i EMPTY_STATE_MY_ADS = new i("EMPTY_STATE_MY_ADS", 0);
    public static final i EMPTY_STATE_MY_ADS_NO_SEARCH_RESULT = new i("EMPTY_STATE_MY_ADS_NO_SEARCH_RESULT", 1);
    public static final i EMPTY_STATE_MY_ADS_SEARCH_HINT = new i("EMPTY_STATE_MY_ADS_SEARCH_HINT", 2);
    public static final i EMPTY_STATE_OTHER_USER_ADS = new i("EMPTY_STATE_OTHER_USER_ADS", 3);
    public static final i EMPTY_STATE_FAVORITES = new i("EMPTY_STATE_FAVORITES", 4);
    public static final i EMPTY_STATE_FOLLOWED_USERS = new i("EMPTY_STATE_FOLLOWED_USERS", 5);
    public static final i EMPTY_STATE_SAVED_SEARCHES = new i("EMPTY_STATE_SAVED_SEARCHES", 6);
    public static final i EMPTY_STATE_CONVERSATIONS = new i("EMPTY_STATE_CONVERSATIONS", 7);
    public static final i EMPTY_STATE_NOTIFICATIONS = new i("EMPTY_STATE_NOTIFICATIONS", 8);
    public static final i EMPTY_STATE_EASY_ANALYTICS = new i("EMPTY_STATE_EASY_ANALYTICS", 9);
    public static final i EMPTY_STATE_FOLLOWERS = new i("EMPTY_STATE_FOLLOWERS", 10);
    public static final i ERROR_STATE_NO_NETWORK = new i("ERROR_STATE_NO_NETWORK", 11);
    public static final i ERROR_STATE_GDPR = new i("ERROR_STATE_GDPR", 12);
    public static final i ERROR_STATE_GLOBAL = new i("ERROR_STATE_GLOBAL", 13);
    public static final i ERROR_STATE_USER_ADS_SEARCH_FILTER = new i("ERROR_STATE_USER_ADS_SEARCH_FILTER", 14);

    private static final /* synthetic */ i[] $values() {
        return new i[]{EMPTY_STATE_MY_ADS, EMPTY_STATE_MY_ADS_NO_SEARCH_RESULT, EMPTY_STATE_MY_ADS_SEARCH_HINT, EMPTY_STATE_OTHER_USER_ADS, EMPTY_STATE_FAVORITES, EMPTY_STATE_FOLLOWED_USERS, EMPTY_STATE_SAVED_SEARCHES, EMPTY_STATE_CONVERSATIONS, EMPTY_STATE_NOTIFICATIONS, EMPTY_STATE_EASY_ANALYTICS, EMPTY_STATE_FOLLOWERS, ERROR_STATE_NO_NETWORK, ERROR_STATE_GDPR, ERROR_STATE_GLOBAL, ERROR_STATE_USER_ADS_SEARCH_FILTER};
    }

    static {
        i[] iVarArr$values = $values();
        $VALUES = iVarArr$values;
        $ENTRIES = io.ktor.http.g0.d(iVarArr$values);
    }

    private i(String str, int i) {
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
}
