package ebk.ui.payment.intro;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final c BUYER = new c("BUYER", 0);
    public static final c BUYER_NO_CONVERSATION = new c("BUYER_NO_CONVERSATION", 1);
    public static final c BUYER_FROM_PAYMENT_BADGE = new c("BUYER_FROM_PAYMENT_BADGE", 2);
    public static final c SELLER = new c("SELLER", 3);
    public static final c SELLER_FROM_SETTINGS = new c("SELLER_FROM_SETTINGS", 4);
    public static final c SELLER_FROM_MY_ADS = new c("SELLER_FROM_MY_ADS", 5);
    public static final c SELLER_FROM_POST_AD_SUCCESS = new c("SELLER_FROM_POST_AD_SUCCESS", 6);

    private static final /* synthetic */ c[] $values() {
        return new c[]{BUYER, BUYER_NO_CONVERSATION, BUYER_FROM_PAYMENT_BADGE, SELLER, SELLER_FROM_SETTINGS, SELLER_FROM_MY_ADS, SELLER_FROM_POST_AD_SUCCESS};
    }

    static {
        c[] cVarArr$values = $values();
        $VALUES = cVarArr$values;
        $ENTRIES = g0.d(cVarArr$values);
    }

    private c(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }
}
