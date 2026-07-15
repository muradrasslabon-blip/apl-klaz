package ebk.ui.payment.dispute.timeline.composables;

import ebk.data.entities.models.payment.dispute.v1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class f0 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[v1.values().length];
        try {
            iArr[v1.DISPUTE_CREATED_SNAD_SELLER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[v1.DISPUTE_CREATED_SNAD_BUYER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[v1.DISPUTE_CREATED_SNAD_PRIO_BUYER.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[v1.DISPUTE_CREATED_SNAD_PRIO_SELLER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[v1.ASP_DISCOUNT_ACCEPTED_BUYER.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[v1.ASP_DISCOUNT_ACCEPTED_SELLER.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[v1.ASP_RR_ACCEPTED_NO_RETURN_SELLER.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[v1.ASP_RR_SELLER_ACCEPTED_SELLER.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[v1.ASP_SHIPPING_UPDATED_SELLER.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[v1.ASP_SHIPPING_UPDATED_REPORT_PROBLEM_DISABLED_SELLER.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[v1.ASP_SHIPPING_TIMED_OUT_SELLER.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr[v1.ASP_SHIPPING_TIMED_OUT_REPORT_PROBLEM_DISABLED_SELLER.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr[v1.ASP_REJECTED_SELLER.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr[v1.ASP_RR_SELLER_ACCEPTED_BUYER.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr[v1.ASP_ITEM_MARKED_AS_SHIPPED_BUYER.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr[v1.ASP_ITEM_MARKED_AS_SHIPPED_SELLER.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr[v1.ASP_ITEM_MARKED_AS_SHIPPED_REPORT_PROBLEM_DISABLED_SELLER.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr[v1.ASP_ITEM_ACCEPTED_BUYER.ordinal()] = 18;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr[v1.ASP_SHIPPING_UPDATED_BUYER.ordinal()] = 19;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr[v1.ASP_REJECTED_BUYER.ordinal()] = 20;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr[v1.ASP_OFFER_TIMED_OUT_BUYER.ordinal()] = 21;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr[v1.ASP_RR_ACCEPTED_NO_RETURN_BUYER.ordinal()] = 22;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr[v1.ASP_OFFER_TIMED_OUT_SELLER.ordinal()] = 23;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr[v1.DISPUTE_CREATED_INR_BUYER.ordinal()] = 24;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            iArr[v1.DISPUTE_CREATED_INR_SELLER.ordinal()] = 25;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            iArr[v1.DISPUTE_CREATED_OTHER_BUYER.ordinal()] = 26;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            iArr[v1.DISPUTE_CREATED_OTHER_SELLER.ordinal()] = 27;
        } catch (NoSuchFieldError unused27) {
        }
        try {
            iArr[v1.ASP_ITEM_ACCEPTED_SELLER.ordinal()] = 28;
        } catch (NoSuchFieldError unused28) {
        }
        try {
            iArr[v1.ASP_ITEM_NOT_RECEIVED_SELLER.ordinal()] = 29;
        } catch (NoSuchFieldError unused29) {
        }
        try {
            iArr[v1.ASP_ITEM_NOT_ACCEPTED_SELLER.ordinal()] = 30;
        } catch (NoSuchFieldError unused30) {
        }
        try {
            iArr[v1.ASP_SHIPPING_TIMED_OUT_BUYER.ordinal()] = 31;
        } catch (NoSuchFieldError unused31) {
        }
        try {
            iArr[v1.ASP_ITEM_NOT_RECEIVED_BUYER.ordinal()] = 32;
        } catch (NoSuchFieldError unused32) {
        }
        try {
            iArr[v1.ASP_ITEM_NOT_ACCEPTED_BUYER.ordinal()] = 33;
        } catch (NoSuchFieldError unused33) {
        }
        try {
            iArr[v1.DISPUTE_MEDIATION_ESCALATED_BUYER.ordinal()] = 34;
        } catch (NoSuchFieldError unused34) {
        }
        try {
            iArr[v1.DISPUTE_RESOLVED_BY_AGENT_BUYER.ordinal()] = 35;
        } catch (NoSuchFieldError unused35) {
        }
        try {
            iArr[v1.DISPUTE_RESOLVED_BY_BUYER_BUYER.ordinal()] = 36;
        } catch (NoSuchFieldError unused36) {
        }
        try {
            iArr[v1.DISPUTE_RESOLVED_BY_AGENT_SELLER.ordinal()] = 37;
        } catch (NoSuchFieldError unused37) {
        }
        try {
            iArr[v1.DISPUTE_RESOLVED_BY_BUYER_SELLER.ordinal()] = 38;
        } catch (NoSuchFieldError unused38) {
        }
        try {
            iArr[v1.DISPUTE_RESOLVED_BY_ESCALATION_TIMED_OUT_SELLER.ordinal()] = 39;
        } catch (NoSuchFieldError unused39) {
        }
        try {
            iArr[v1.DISPUTE_RESOLVED_BY_ESCALATION_TIMED_OUT_BUYER.ordinal()] = 40;
        } catch (NoSuchFieldError unused40) {
        }
        try {
            iArr[v1.DISPUTE_MEDIATION_ESCALATED_SELLER.ordinal()] = 41;
        } catch (NoSuchFieldError unused41) {
        }
        try {
            iArr[v1.ASP_RECEIPT_TIMED_OUT_BUYER.ordinal()] = 42;
        } catch (NoSuchFieldError unused42) {
        }
        try {
            iArr[v1.ASP_RECEIPT_TIMED_OUT_SELLER.ordinal()] = 43;
        } catch (NoSuchFieldError unused43) {
        }
        try {
            iArr[v1.DISPUTE_PROCESS_SURVEY_BUYER.ordinal()] = 44;
        } catch (NoSuchFieldError unused44) {
        }
        try {
            iArr[v1.DISPUTE_PROCESS_SURVEY_SELLER.ordinal()] = 45;
        } catch (NoSuchFieldError unused45) {
        }
        a = iArr;
    }
}
