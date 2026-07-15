package ebk.ui.msgbox.messages.handler;

import ebk.data.entities.models.messagebox.u0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[u0.values().length];
        try {
            iArr[u0.PAY_NOW_ACTION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[u0.BUY_NOW_ACTION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[u0.MARK_ITEM_AS_RECEIVED_ACTION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[u0.MARK_ITEM_AS_SHIPPED_ACTION.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[u0.PERFORM_SELLER_VERIFICATION_ACTION.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[u0.REPORT_PROBLEM_BUYER_ACTION.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[u0.REPORT_PROBLEM_SELLER_ACTION.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[u0.SHOW_PENDING_TRANSACTION_INFO_ACTION.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[u0.SHOW_DISPUTE_ACTION.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[u0.MAKE_OFFER_BUYER_ACTION.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[u0.MAKE_COUNTER_OFFER_ACTION.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr[u0.ACCEPT_BUYER_OFFER_ACTION.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr[u0.ACCEPT_BUYER_OFFER_LEARN_MORE_ACTION.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr[u0.ACCEPT_SELLER_OFFER_ACTION.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr[u0.CANCEL_OFFER_ACTION.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr[u0.GENERATE_SHIPPING_LABEL_ACTION.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr[u0.RETRIEVE_SHIPPING_TRACKING_INFO_ACTION.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr[u0.RETRIEVE_SHIPPING_LABEL_ACTION.ordinal()] = 18;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr[u0.TAKE_SURVEY_ACTION.ordinal()] = 19;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr[u0.REFUND_TRANSACTION_ACTION.ordinal()] = 20;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr[u0.OPEN_EXTERNAL_PAGE_ACTION.ordinal()] = 21;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr[u0.CONFIRM_BUY_NOW_ACTION.ordinal()] = 22;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr[u0.SHOW_BUY_NOW_CONFIRMATION_BUYER_INFO_ACTION.ordinal()] = 23;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr[u0.WITHDRAW_OFFER_ACTION.ordinal()] = 24;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            iArr[u0.OPEN_IN_DISPUTE_CENTER_ACTION.ordinal()] = 25;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            iArr[u0.UNKNOWN.ordinal()] = 26;
        } catch (NoSuchFieldError unused26) {
        }
        a = iArr;
    }
}
