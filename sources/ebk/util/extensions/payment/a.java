package ebk.util.extensions.payment;

import ebk.data.entities.models.payment.n2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[n2.values().length];
        try {
            iArr[n2.SEPA.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[n2.CREDITCARD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[n2.GOOGLE_PAY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[n2.KLARNA_PAY_NOW.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
