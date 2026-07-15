package ebk.ui.payment.status.adapter.viewholder.status;

import ebk.data.entities.models.payment.o7;
import ebk.data.entities.models.payment.w7;
import ebk.data.entities.models.payment.y7;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;

    static {
        int[] iArr = new int[y7.values().length];
        try {
            iArr[y7.PAY_NOW_ACTION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[y7.BUY_NOW_ACTION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[y7.MARK_ITEM_AS_RECEIVED_ACTION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[y7.MARK_ITEM_AS_SHIPPED_ACTION.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[y7.PERFORM_SELLER_VERIFICATION_ACTION.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[y7.REPORT_PROBLEM_BUYER_ACTION.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[y7.REPORT_PROBLEM_SELLER_ACTION.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[y7.SHOW_PENDING_TRANSACTION_INFO_ACTION.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[y7.SHOW_DISPUTE_ACTION.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[y7.MAKE_OFFER_BUYER_ACTION.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[y7.MAKE_COUNTER_OFFER_ACTION.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr[y7.ACCEPT_BUYER_OFFER_ACTION.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr[y7.ACCEPT_BUYER_OFFER_LEARN_MORE_ACTION.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr[y7.ACCEPT_SELLER_OFFER_ACTION.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr[y7.CANCEL_OFFER_LEARN_MORE_ACTION.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr[y7.CANCEL_OFFER_ACTION.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr[y7.GENERATE_SHIPPING_LABEL_ACTION.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr[y7.RETRIEVE_SHIPPING_LABEL_ACTION.ordinal()] = 18;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr[y7.REFUND_TRANSACTION_ACTION.ordinal()] = 19;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr[y7.BUY_NOW_CONFIRMATION_SELLER_NEXT_STEPS_ACTION.ordinal()] = 20;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr[y7.BUY_NOW_CONFIRMATION_BUYER_INFO_ACTION.ordinal()] = 21;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr[y7.WITHDRAW_OFFER_ACTION.ordinal()] = 22;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr[y7.OPEN_IN_DISPUTE_CENTER_ACTION.ordinal()] = 23;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr[y7.UNKNOWN.ordinal()] = 24;
        } catch (NoSuchFieldError unused24) {
        }
        a = iArr;
        int[] iArr2 = new int[o7.values().length];
        try {
            iArr2[o7.FULL_PROMOTION.ordinal()] = 1;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            iArr2[o7.INTEGRATED.ordinal()] = 2;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            iArr2[o7.MANUAL.ordinal()] = 3;
        } catch (NoSuchFieldError unused27) {
        }
        b = iArr2;
        int[] iArr3 = new int[w7.values().length];
        try {
            iArr3[w7.UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError unused28) {
        }
        try {
            iArr3[w7.PRIMARY.ordinal()] = 2;
        } catch (NoSuchFieldError unused29) {
        }
        try {
            iArr3[w7.SECONDARY.ordinal()] = 3;
        } catch (NoSuchFieldError unused30) {
        }
        try {
            iArr3[w7.TERTIARY.ordinal()] = 4;
        } catch (NoSuchFieldError unused31) {
        }
        try {
            iArr3[w7.GHOST.ordinal()] = 5;
        } catch (NoSuchFieldError unused32) {
        }
        try {
            iArr3[w7.CRITICAL.ordinal()] = 6;
        } catch (NoSuchFieldError unused33) {
        }
        c = iArr3;
    }
}
