package ebk.ui.post_ad.entities;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ h[] $VALUES;
    public static final h Title = new h("Title", 0);
    public static final h Category = new h("Category", 1);
    public static final h Description = new h("Description", 2);
    public static final h KareAddressInput = new h("KareAddressInput", 3);
    public static final h Attributes = new h("Attributes", 4);
    public static final h Price = new h("Price", 5);
    public static final h Shipping = new h("Shipping", 6);
    public static final h BuyNow = new h("BuyNow", 7);
    public static final h Profile = new h("Profile", 8);

    private static final /* synthetic */ h[] $values() {
        return new h[]{Title, Category, Description, KareAddressInput, Attributes, Price, Shipping, BuyNow, Profile};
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
