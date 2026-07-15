package ebk.data.entities.models.payment;

import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r0 implements kotlinx.serialization.internal.b0 {
    public static final r0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        r0 r0Var = new r0();
        a = r0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.PaymentAnalyticsData", r0Var, 12);
        b1Var.k("offerId", true);
        b1Var.k("itemPriceInEuroCent", true);
        b1Var.k("buyerFeeInEuroCent", true);
        b1Var.k("buyerTotalInEuroCent", true);
        b1Var.k("sellerTotalInEuroCent", true);
        b1Var.k("shippingType", true);
        b1Var.k("shippingCostInEuroCent", true);
        b1Var.k("carrier", true);
        b1Var.k("voucherId", true);
        b1Var.k("campaignName", true);
        b1Var.k("paymentId", true);
        b1Var.k("negotiationId", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        kotlinx.serialization.internal.j0 j0Var = kotlinx.serialization.internal.j0.a;
        return new kotlinx.serialization.b[]{o1Var, j0Var, j0Var, j0Var, j0Var, o1Var, j0Var, o1Var, o1Var, o1Var, o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        int iK4 = 0;
        int iK5 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = aVarB.m(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    iK = aVarB.k(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    iK2 = aVarB.k(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    iK3 = aVarB.k(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    iK4 = aVarB.k(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    strM2 = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    iK5 = aVarB.k(eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    strM3 = aVarB.m(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    strM4 = aVarB.m(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                case 9:
                    strM5 = aVarB.m(eVar, 9);
                    i |= 512;
                    break;
                case 10:
                    strM6 = aVarB.m(eVar, 10);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    break;
                case 11:
                    strM7 = aVarB.m(eVar, 11);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new PaymentAnalyticsData(i, strM, iK, iK2, iK3, iK4, strM2, iK5, strM3, strM4, strM5, strM6, strM7);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        PaymentAnalyticsData paymentAnalyticsData = (PaymentAnalyticsData) obj;
        paymentAnalyticsData.getClass();
        String str = paymentAnalyticsData.l;
        String str2 = paymentAnalyticsData.k;
        String str3 = paymentAnalyticsData.j;
        String str4 = paymentAnalyticsData.i;
        String str5 = paymentAnalyticsData.h;
        int i = paymentAnalyticsData.g;
        String str6 = paymentAnalyticsData.f;
        int i2 = paymentAnalyticsData.e;
        int i3 = paymentAnalyticsData.d;
        int i4 = paymentAnalyticsData.c;
        int i5 = paymentAnalyticsData.b;
        String str7 = paymentAnalyticsData.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str7, "")) {
            bVarB.B(eVar, 0, str7);
        }
        if (bVarB.q(eVar) || i5 != -1) {
            bVarB.w(1, i5, eVar);
        }
        if (bVarB.q(eVar) || i4 != -1) {
            bVarB.w(2, i4, eVar);
        }
        if (bVarB.q(eVar) || i3 != -1) {
            bVarB.w(3, i3, eVar);
        }
        if (bVarB.q(eVar) || i2 != -1) {
            bVarB.w(4, i2, eVar);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str6, "")) {
            bVarB.B(eVar, 5, str6);
        }
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(6, i, eVar);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str5, "")) {
            bVarB.B(eVar, 7, str5);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str4, "")) {
            bVarB.B(eVar, 8, str4);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 9, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 10, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 11, str);
        }
        bVarB.c(eVar);
    }
}
