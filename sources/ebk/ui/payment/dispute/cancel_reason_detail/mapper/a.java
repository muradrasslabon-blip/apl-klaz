package ebk.ui.payment.dispute.cancel_reason_detail.mapper;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ebk.ui.payment.dispute.common.models.b.values().length];
        try {
            iArr[ebk.ui.payment.dispute.common.models.b.MORE_INFO.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ebk.ui.payment.dispute.common.models.b.INR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ebk.ui.payment.dispute.common.models.b.GHOSTING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ebk.ui.payment.dispute.common.models.b.SNAD.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
