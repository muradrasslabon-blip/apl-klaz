package ebk.ui.payment.dispute.create_dispute.compose;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class c {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ebk.ui.payment.dispute.common.models.g.values().length];
        try {
            iArr[ebk.ui.payment.dispute.common.models.g.STEP_1_SNAD_INR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ebk.ui.payment.dispute.common.models.g.STEP_2_SNAD_INR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ebk.ui.payment.dispute.common.models.g.STEP_3_SNAD.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ebk.ui.payment.dispute.common.models.g.STEP_4_SNAD.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ebk.ui.payment.dispute.common.models.g.SUCCESS.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        a = iArr;
        int[] iArr2 = new int[ebk.ui.payment.dispute.common.models.f.values().length];
        try {
            iArr2[ebk.ui.payment.dispute.common.models.f.INR.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[ebk.ui.payment.dispute.common.models.f.SNAD.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[ebk.ui.payment.dispute.common.models.f.SNAD_PRIORITY.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        b = iArr2;
    }
}
