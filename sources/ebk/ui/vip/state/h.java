package ebk.ui.vip.state;

import com.google.android.gms.auth.api.phone.IncomingCallRetriever;
import ebk.data.entities.models.search.SavedSearch;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ h[] $VALUES;
    public static final h NONE = new h(SavedSearch.PUSH_TARGET_NONE, 0);
    public static final h CALL = new h("CALL", 1);
    public static final h MESSAGE = new h(IncomingCallRetriever.ACTIVITY_RESULT_INTENT_EXTRA_MESSAGE, 2);
    public static final h CONTACT = new h("CONTACT", 3);
    public static final h MAKE_OFFER = new h("MAKE_OFFER", 4);
    public static final h BUY_NOW = new h("BUY_NOW", 5);
    public static final h SHARE = new h("SHARE", 6);
    public static final h EDIT = new h("EDIT", 7);
    public static final h POST_AD = new h("POST_AD", 8);

    private static final /* synthetic */ h[] $values() {
        return new h[]{NONE, CALL, MESSAGE, CONTACT, MAKE_OFFER, BUY_NOW, SHARE, EDIT, POST_AD};
    }

    static {
        h[] hVarArr$values = $values();
        $VALUES = hVarArr$values;
        $ENTRIES = io.ktor.http.g0.d(hVarArr$values);
    }

    private h(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) $VALUES.clone();
    }
}
