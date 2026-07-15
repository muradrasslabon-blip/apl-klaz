package ebk.data.entities.models.notification_center;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ c0[] $VALUES;
    public static final c0 UNKNOWN = new c0("UNKNOWN", 0);
    public static final c0 SAVED_SEARCH = new c0("SAVED_SEARCH", 1);
    public static final c0 FOLLOW_USER = new c0("FOLLOW_USER", 2);
    public static final c0 FOLLOW_AD = new c0("FOLLOW_AD", 3);
    public static final c0 FOLLOW_AD_LIVE_SINCE_14_DAYS = new c0("FOLLOW_AD_LIVE_SINCE_14_DAYS", 4);
    public static final c0 FOLLOW_AD_DESCRIPTION_CHANGED = new c0("FOLLOW_AD_DESCRIPTION_CHANGED", 5);
    public static final c0 FOLLOW_AD_IMAGE_ADDED = new c0("FOLLOW_AD_IMAGE_ADDED", 6);
    public static final c0 GENERIC_PUSH = new c0("GENERIC_PUSH", 7);
    public static final c0 FOLLOWER_TARGETING = new c0("FOLLOWER_TARGETING", 8);
    public static final c0 WATCHLIST_TARGETING = new c0("WATCHLIST_TARGETING", 9);
    public static final c0 TRANSACTION_FEEDBACK = new c0("TRANSACTION_FEEDBACK", 10);

    private static final /* synthetic */ c0[] $values() {
        return new c0[]{UNKNOWN, SAVED_SEARCH, FOLLOW_USER, FOLLOW_AD, FOLLOW_AD_LIVE_SINCE_14_DAYS, FOLLOW_AD_DESCRIPTION_CHANGED, FOLLOW_AD_IMAGE_ADDED, GENERIC_PUSH, FOLLOWER_TARGETING, WATCHLIST_TARGETING, TRANSACTION_FEEDBACK};
    }

    static {
        c0[] c0VarArr$values = $values();
        $VALUES = c0VarArr$values;
        $ENTRIES = g0.d(c0VarArr$values);
    }

    private c0(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) $VALUES.clone();
    }
}
