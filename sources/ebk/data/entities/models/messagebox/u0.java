package ebk.data.entities.models.messagebox;

import java.lang.annotation.Annotation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class u0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ u0[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final t0 Companion;
    public static final u0 UNKNOWN = new u0("UNKNOWN", 0);
    public static final u0 ACCEPT_BUYER_OFFER_ACTION = new u0("ACCEPT_BUYER_OFFER_ACTION", 1);
    public static final u0 ACCEPT_BUYER_OFFER_LEARN_MORE_ACTION = new u0("ACCEPT_BUYER_OFFER_LEARN_MORE_ACTION", 2);
    public static final u0 ACCEPT_SELLER_OFFER_ACTION = new u0("ACCEPT_SELLER_OFFER_ACTION", 3);
    public static final u0 CANCEL_OFFER_ACTION = new u0("CANCEL_OFFER_ACTION", 4);
    public static final u0 MARK_ITEM_AS_RECEIVED_ACTION = new u0("MARK_ITEM_AS_RECEIVED_ACTION", 5);
    public static final u0 MARK_ITEM_AS_SHIPPED_ACTION = new u0("MARK_ITEM_AS_SHIPPED_ACTION", 6);
    public static final u0 GENERATE_SHIPPING_LABEL_ACTION = new u0("GENERATE_SHIPPING_LABEL_ACTION", 7);
    public static final u0 RETRIEVE_SHIPPING_LABEL_ACTION = new u0("RETRIEVE_SHIPPING_LABEL_ACTION", 8);
    public static final u0 PERFORM_SELLER_VERIFICATION_ACTION = new u0("PERFORM_SELLER_VERIFICATION_ACTION", 9);
    public static final u0 REPORT_PROBLEM_BUYER_ACTION = new u0("REPORT_PROBLEM_BUYER_ACTION", 10);
    public static final u0 REPORT_PROBLEM_SELLER_ACTION = new u0("REPORT_PROBLEM_SELLER_ACTION", 11);
    public static final u0 SHOW_PENDING_TRANSACTION_INFO_ACTION = new u0("SHOW_PENDING_TRANSACTION_INFO_ACTION", 12);
    public static final u0 SHOW_DISPUTE_ACTION = new u0("SHOW_DISPUTE_ACTION", 13);
    public static final u0 PAY_NOW_ACTION = new u0("PAY_NOW_ACTION", 14);
    public static final u0 BUY_NOW_ACTION = new u0("BUY_NOW_ACTION", 15);
    public static final u0 MAKE_OFFER_BUYER_ACTION = new u0("MAKE_OFFER_BUYER_ACTION", 16);
    public static final u0 MAKE_COUNTER_OFFER_ACTION = new u0("MAKE_COUNTER_OFFER_ACTION", 17);
    public static final u0 CONFIRM_BUY_NOW_ACTION = new u0("CONFIRM_BUY_NOW_ACTION", 18);
    public static final u0 SHOW_BUY_NOW_CONFIRMATION_BUYER_INFO_ACTION = new u0("SHOW_BUY_NOW_CONFIRMATION_BUYER_INFO_ACTION", 19);
    public static final u0 REFUND_TRANSACTION_ACTION = new u0("REFUND_TRANSACTION_ACTION", 20);
    public static final u0 RETRIEVE_SHIPPING_TRACKING_INFO_ACTION = new u0("RETRIEVE_SHIPPING_TRACKING_INFO_ACTION", 21);
    public static final u0 OPEN_EXTERNAL_PAGE_ACTION = new u0("OPEN_EXTERNAL_PAGE_ACTION", 22);
    public static final u0 TAKE_SURVEY_ACTION = new u0("TAKE_SURVEY_ACTION", 23);
    public static final u0 WITHDRAW_OFFER_ACTION = new u0("WITHDRAW_OFFER_ACTION", 24);
    public static final u0 OPEN_IN_DISPUTE_CENTER_ACTION = new u0("OPEN_IN_DISPUTE_CENTER_ACTION", 25);

    private static final /* synthetic */ u0[] $values() {
        return new u0[]{UNKNOWN, ACCEPT_BUYER_OFFER_ACTION, ACCEPT_BUYER_OFFER_LEARN_MORE_ACTION, ACCEPT_SELLER_OFFER_ACTION, CANCEL_OFFER_ACTION, MARK_ITEM_AS_RECEIVED_ACTION, MARK_ITEM_AS_SHIPPED_ACTION, GENERATE_SHIPPING_LABEL_ACTION, RETRIEVE_SHIPPING_LABEL_ACTION, PERFORM_SELLER_VERIFICATION_ACTION, REPORT_PROBLEM_BUYER_ACTION, REPORT_PROBLEM_SELLER_ACTION, SHOW_PENDING_TRANSACTION_INFO_ACTION, SHOW_DISPUTE_ACTION, PAY_NOW_ACTION, BUY_NOW_ACTION, MAKE_OFFER_BUYER_ACTION, MAKE_COUNTER_OFFER_ACTION, CONFIRM_BUY_NOW_ACTION, SHOW_BUY_NOW_CONFIRMATION_BUYER_INFO_ACTION, REFUND_TRANSACTION_ACTION, RETRIEVE_SHIPPING_TRACKING_INFO_ACTION, OPEN_EXTERNAL_PAGE_ACTION, TAKE_SURVEY_ACTION, WITHDRAW_OFFER_ACTION, OPEN_IN_DISPUTE_CENTER_ACTION};
    }

    static {
        u0[] u0VarArr$values = $values();
        $VALUES = u0VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(u0VarArr$values);
        Companion = new t0();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new a(13));
    }

    private u0(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return kotlinx.serialization.internal.z0.e("ebk.data.entities.models.messagebox.MessageActionType", values(), new String[]{"", "ACCEPT_BUYER_OFFER_ACTION", "ACCEPT_BUYER_OFFER_LEARN_MORE_ACTION", "ACCEPT_SELLER_OFFER_ACTION", "CANCEL_OFFER_ACTION", "MARK_ITEM_AS_RECEIVED_ACTION", "MARK_ITEM_AS_SHIPPED_ACTION", "GENERATE_SHIPPING_LABEL_ACTION", "RETRIEVE_SHIPPING_LABEL_ACTION", "PERFORM_SELLER_VERIFICATION_ACTION", "REPORT_PROBLEM_BUYER_ACTION", "REPORT_PROBLEM_SELLER_ACTION", "SHOW_PENDING_TRANSACTION_INFO_ACTION", "SHOW_DISPUTE_ACTION", "PAY_NOW_ACTION", "BUY_NOW_ACTION", "MAKE_OFFER_BUYER_ACTION", "MAKE_COUNTER_OFFER_ACTION", "CONFIRM_BUY_NOW_ACTION", "SHOW_BUY_NOW_CONFIRMATION_BUYER_INFO_ACTION", "REFUND_TRANSACTION_ACTION", "RETRIEVE_SHIPPING_TRACKING_INFO_ACTION", "OPEN_EXTERNAL_PAGE_ACTION", "TAKE_SURVEY_ACTION", "WITHDRAW_OFFER_ACTION", "OPEN_IN_DISPUTE_CENTER_ACTION"}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static u0 valueOf(String str) {
        return (u0) Enum.valueOf(u0.class, str);
    }

    public static u0[] values() {
        return (u0[]) $VALUES.clone();
    }
}
