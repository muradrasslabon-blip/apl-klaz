package ebk.data.entities.models.payment.dispute;

import java.lang.annotation.Annotation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class m2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ m2[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final l2 Companion;
    public static final m2 SELLER_REJECTED_ASP = new m2("SELLER_REJECTED_ASP", 0);
    public static final m2 SELLER_ACCEPTED_RR = new m2("SELLER_ACCEPTED_RR", 1);
    public static final m2 SELLER_ACCEPTED_DISCOUNT = new m2("SELLER_ACCEPTED_DISCOUNT", 2);
    public static final m2 ITEM_ACCEPTED = new m2("ITEM_ACCEPTED", 3);
    public static final m2 SELLER_ACCEPTED_RR_WITH_NO_RETURN = new m2("SELLER_ACCEPTED_RR_WITH_NO_RETURN", 4);
    public static final m2 ITEM_MARKED_AS_SHIPPED = new m2("ITEM_MARKED_AS_SHIPPED", 5);
    public static final m2 SHIPPING_UPDATED = new m2("SHIPPING_UPDATED", 6);
    public static final m2 ITEM_NOT_ACCEPTED = new m2("ITEM_NOT_ACCEPTED", 7);
    public static final m2 ITEM_NOT_RECEIVED = new m2("ITEM_NOT_RECEIVED", 8);

    private static final /* synthetic */ m2[] $values() {
        return new m2[]{SELLER_REJECTED_ASP, SELLER_ACCEPTED_RR, SELLER_ACCEPTED_DISCOUNT, ITEM_ACCEPTED, SELLER_ACCEPTED_RR_WITH_NO_RETURN, ITEM_MARKED_AS_SHIPPED, SHIPPING_UPDATED, ITEM_NOT_ACCEPTED, ITEM_NOT_RECEIVED};
    }

    static {
        m2[] m2VarArr$values = $values();
        $VALUES = m2VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(m2VarArr$values);
        Companion = new l2();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new i(23));
    }

    private m2(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return kotlinx.serialization.internal.z0.e("ebk.data.entities.models.payment.dispute.PaymentDisputeAspTransitionType", values(), new String[]{"SELLER_REJECTED_ASP", "SELLER_ACCEPTED_RR", "SELLER_ACCEPTED_DISCOUNT", "ITEM_ACCEPTED", "SELLER_ACCEPTED_RR_WITH_NO_RETURN", "ITEM_MARKED_AS_SHIPPED", "SHIPPING_UPDATED", "ITEM_NOT_ACCEPTED", "ITEM_NOT_RECEIVED"}, new Annotation[][]{null, null, null, null, null, null, null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static m2 valueOf(String str) {
        return (m2) Enum.valueOf(m2.class, str);
    }

    public static m2[] values() {
        return (m2[]) $VALUES.clone();
    }
}
