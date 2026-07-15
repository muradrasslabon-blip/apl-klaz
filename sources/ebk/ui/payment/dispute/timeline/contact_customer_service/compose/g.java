package ebk.ui.payment.dispute.timeline.contact_customer_service.compose;

import ebk.ui.payment.dispute.timeline.contact_customer_service.state.ContactCustomerServiceStep;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class g {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ContactCustomerServiceStep.values().length];
        try {
            iArr[ContactCustomerServiceStep.REVIEW.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ContactCustomerServiceStep.ADDITIONAL_INFO.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ContactCustomerServiceStep.SUCCESS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
