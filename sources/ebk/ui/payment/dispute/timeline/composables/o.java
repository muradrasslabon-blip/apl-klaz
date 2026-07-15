package ebk.ui.payment.dispute.timeline.composables;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class o {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ebk.ui.payment.dispute.timeline.c.values().length];
        try {
            iArr[ebk.ui.payment.dispute.timeline.c.LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ebk.ui.payment.dispute.timeline.c.FAILURE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ebk.ui.payment.dispute.timeline.c.TIMELINE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ebk.ui.payment.dispute.timeline.c.DISPUTE_DESCRIPTION.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ebk.ui.payment.dispute.timeline.c.DISPUTE_RESOLUTION_SELECTION.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[ebk.ui.payment.dispute.timeline.c.DISPUTE_RESOLUTION_CONFIRMATION.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[ebk.ui.payment.dispute.timeline.c.DISPUTE_RETURN_ADDRESS_SELECTION.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[ebk.ui.payment.dispute.timeline.c.DISPUTE_RETURN_ADDRESS_SUBMIT.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[ebk.ui.payment.dispute.timeline.c.SUCCESS.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        a = iArr;
    }
}
