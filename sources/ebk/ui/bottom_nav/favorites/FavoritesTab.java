package ebk.ui.bottom_nav.favorites;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class FavoritesTab {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ FavoritesTab[] $VALUES;
    public static final FavoritesTab WATCHLIST = new FavoritesTab("WATCHLIST", 0);
    public static final FavoritesTab SAVED_SEARCHES = new FavoritesTab("SAVED_SEARCHES", 1);
    public static final FavoritesTab FOLLOWED_USERS = new FavoritesTab("FOLLOWED_USERS", 2);

    private static final /* synthetic */ FavoritesTab[] $values() {
        return new FavoritesTab[]{WATCHLIST, SAVED_SEARCHES, FOLLOWED_USERS};
    }

    static {
        FavoritesTab[] favoritesTabArr$values = $values();
        $VALUES = favoritesTabArr$values;
        $ENTRIES = g0.d(favoritesTabArr$values);
    }

    private FavoritesTab(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static FavoritesTab valueOf(String str) {
        return (FavoritesTab) Enum.valueOf(FavoritesTab.class, str);
    }

    public static FavoritesTab[] values() {
        return (FavoritesTab[]) $VALUES.clone();
    }
}
