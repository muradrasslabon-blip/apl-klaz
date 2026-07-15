package ebk.data.entities.models.payment;

import java.lang.annotation.Annotation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class y7 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ y7[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final x7 Companion;
    public static final y7 UNKNOWN = new y7("UNKNOWN", 0);
    public static final y7 PAY_NOW_ACTION = new y7("PAY_NOW_ACTION", 1);
    public static final y7 BUY_NOW_ACTION = new y7("BUY_NOW_ACTION", 2);
    public static final y7 MARK_ITEM_AS_RECEIVED_ACTION = new y7("MARK_ITEM_AS_RECEIVED_ACTION", 3);
    public static final y7 MARK_ITEM_AS_SHIPPED_ACTION = new y7("MARK_ITEM_AS_SHIPPED_ACTION", 4);
    public static final y7 PERFORM_SELLER_VERIFICATION_ACTION = new y7("PERFORM_SELLER_VERIFICATION_ACTION", 5);
    public static final y7 REPORT_PROBLEM_BUYER_ACTION = new y7("REPORT_PROBLEM_BUYER_ACTION", 6);
    public static final y7 REPORT_PROBLEM_SELLER_ACTION = new y7("REPORT_PROBLEM_SELLER_ACTION", 7);
    public static final y7 SHOW_PENDING_TRANSACTION_INFO_ACTION = new y7("SHOW_PENDING_TRANSACTION_INFO_ACTION", 8);
    public static final y7 SHOW_DISPUTE_ACTION = new y7("SHOW_DISPUTE_ACTION", 9);
    public static final y7 MAKE_OFFER_BUYER_ACTION = new y7("MAKE_OFFER_BUYER_ACTION", 10);
    public static final y7 MAKE_COUNTER_OFFER_ACTION = new y7("MAKE_COUNTER_OFFER_ACTION", 11);
    public static final y7 ACCEPT_BUYER_OFFER_ACTION = new y7("ACCEPT_BUYER_OFFER_ACTION", 12);
    public static final y7 ACCEPT_BUYER_OFFER_LEARN_MORE_ACTION = new y7("ACCEPT_BUYER_OFFER_LEARN_MORE_ACTION", 13);
    public static final y7 ACCEPT_SELLER_OFFER_ACTION = new y7("ACCEPT_SELLER_OFFER_ACTION", 14);
    public static final y7 CANCEL_OFFER_ACTION = new y7("CANCEL_OFFER_ACTION", 15);
    public static final y7 CANCEL_OFFER_LEARN_MORE_ACTION = new y7("CANCEL_OFFER_LEARN_MORE_ACTION", 16);
    public static final y7 GENERATE_SHIPPING_LABEL_ACTION = new y7("GENERATE_SHIPPING_LABEL_ACTION", 17);
    public static final y7 RETRIEVE_SHIPPING_LABEL_ACTION = new y7("RETRIEVE_SHIPPING_LABEL_ACTION", 18);
    public static final y7 REFUND_TRANSACTION_ACTION = new y7("REFUND_TRANSACTION_ACTION", 19);
    public static final y7 BUY_NOW_CONFIRMATION_SELLER_NEXT_STEPS_ACTION = new y7("BUY_NOW_CONFIRMATION_SELLER_NEXT_STEPS_ACTION", 20);
    public static final y7 BUY_NOW_CONFIRMATION_BUYER_INFO_ACTION = new y7("BUY_NOW_CONFIRMATION_BUYER_INFO_ACTION", 21);
    public static final y7 WITHDRAW_OFFER_ACTION = new y7("WITHDRAW_OFFER_ACTION", 22);
    public static final y7 OPEN_IN_DISPUTE_CENTER_ACTION = new y7("OPEN_IN_DISPUTE_CENTER_ACTION", 23);

    private static final /* synthetic */ y7[] $values() {
        return new y7[]{UNKNOWN, PAY_NOW_ACTION, BUY_NOW_ACTION, MARK_ITEM_AS_RECEIVED_ACTION, MARK_ITEM_AS_SHIPPED_ACTION, PERFORM_SELLER_VERIFICATION_ACTION, REPORT_PROBLEM_BUYER_ACTION, REPORT_PROBLEM_SELLER_ACTION, SHOW_PENDING_TRANSACTION_INFO_ACTION, SHOW_DISPUTE_ACTION, MAKE_OFFER_BUYER_ACTION, MAKE_COUNTER_OFFER_ACTION, ACCEPT_BUYER_OFFER_ACTION, ACCEPT_BUYER_OFFER_LEARN_MORE_ACTION, ACCEPT_SELLER_OFFER_ACTION, CANCEL_OFFER_ACTION, CANCEL_OFFER_LEARN_MORE_ACTION, GENERATE_SHIPPING_LABEL_ACTION, RETRIEVE_SHIPPING_LABEL_ACTION, REFUND_TRANSACTION_ACTION, BUY_NOW_CONFIRMATION_SELLER_NEXT_STEPS_ACTION, BUY_NOW_CONFIRMATION_BUYER_INFO_ACTION, WITHDRAW_OFFER_ACTION, OPEN_IN_DISPUTE_CENTER_ACTION};
    }

    static {
        y7[] y7VarArr$values = $values();
        $VALUES = y7VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(y7VarArr$values);
        Companion = new x7();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new c5(20));
    }

    private y7(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return kotlinx.serialization.internal.z0.e("ebk.data.entities.models.payment.StatusActionType", values(), new String[]{"", "PAY_NOW_ACTION", "BUY_NOW_ACTION", "MARK_ITEM_AS_RECEIVED_ACTION", "MARK_ITEM_AS_SHIPPED_ACTION", "PERFORM_SELLER_VERIFICATION_ACTION", "REPORT_PROBLEM_BUYER_ACTION", "REPORT_PROBLEM_SELLER_ACTION", "SHOW_PENDING_TRANSACTION_INFO_ACTION", "SHOW_DISPUTE_ACTION", "MAKE_OFFER_BUYER_ACTION", "MAKE_COUNTER_OFFER_ACTION", "ACCEPT_BUYER_OFFER_ACTION", "ACCEPT_BUYER_OFFER_LEARN_MORE_ACTION", "ACCEPT_SELLER_OFFER_ACTION", "CANCEL_OFFER_ACTION", "CANCEL_OFFER_LEARN_MORE_ACTION", "GENERATE_SHIPPING_LABEL_ACTION", "RETRIEVE_SHIPPING_LABEL_ACTION", "REFUND_TRANSACTION_ACTION", "CONFIRM_BUY_NOW_ACTION", "SHOW_BUY_NOW_CONFIRMATION_BUYER_INFO_ACTION", "WITHDRAW_OFFER_ACTION", "OPEN_IN_DISPUTE_CENTER_ACTION"}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static y7 valueOf(String str) {
        return (y7) Enum.valueOf(y7.class, str);
    }

    public static y7[] values() {
        return (y7[]) $VALUES.clone();
    }
}
