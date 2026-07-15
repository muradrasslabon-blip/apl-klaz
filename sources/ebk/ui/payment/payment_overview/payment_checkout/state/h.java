package ebk.ui.payment.payment_overview.payment_checkout.state;

import ebk.data.entities.models.search.SavedSearch;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ h[] $VALUES;
    public static final h NONE = new h(SavedSearch.PUSH_TARGET_NONE, 0);
    public static final h HOME_DELIVERY = new h("HOME_DELIVERY", 1);
    public static final h PUDO = new h("PUDO", 2);

    private static final /* synthetic */ h[] $values() {
        return new h[]{NONE, HOME_DELIVERY, PUDO};
    }

    static {
        h[] hVarArr$values = $values();
        $VALUES = hVarArr$values;
        $ENTRIES = g0.d(hVarArr$values);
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
