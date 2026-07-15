package ebk.ui.user_targeting.state.view_states;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ i[] $VALUES;
    public static final i FOLLOWER = new i("FOLLOWER", 0);
    public static final i FAVORITE = new i("FAVORITE", 1);
    public static final i FOLLOWER_AD = new i("FOLLOWER_AD", 2);
    public static final i FOLLOWER_COMPANY_PAGE = new i("FOLLOWER_COMPANY_PAGE", 3);

    private static final /* synthetic */ i[] $values() {
        return new i[]{FOLLOWER, FAVORITE, FOLLOWER_AD, FOLLOWER_COMPANY_PAGE};
    }

    static {
        i[] iVarArr$values = $values();
        $VALUES = iVarArr$values;
        $ENTRIES = g0.d(iVarArr$values);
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
