package ebk.data.entities.models.payment;

import com.amazon.device.ads.DtbConstants;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u1 implements kotlinx.serialization.internal.b0 {
    public static final u1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        u1 u1Var = new u1();
        a = u1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.PaymentFee", u1Var, 6);
        b1Var.k("buyerFeeInEuroCent", true);
        b1Var.k("offeredPriceInEuroCent", true);
        b1Var.k("totalInEuroCent", true);
        b1Var.k("strikethroughFeeInEuroCent", true);
        b1Var.k("shippingCostInEuroCent", true);
        b1Var.k(DtbConstants.AMZN_BIDDER_TOKEN_KEY, true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.j0 j0Var = kotlinx.serialization.internal.j0.a;
        return new kotlinx.serialization.b[]{j0Var, j0Var, j0Var, j0Var, j0Var, kotlinx.serialization.internal.o1.a};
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
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    iK = aVarB.k(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    iK2 = aVarB.k(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    iK3 = aVarB.k(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    iK4 = aVarB.k(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    iK5 = aVarB.k(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    strM = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new PaymentFee(i, iK, iK2, iK3, strM, iK4, iK5);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        PaymentFee paymentFee = (PaymentFee) obj;
        paymentFee.getClass();
        String str = paymentFee.f;
        int i = paymentFee.e;
        int i2 = paymentFee.d;
        int i3 = paymentFee.c;
        int i4 = paymentFee.b;
        int i5 = paymentFee.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || i5 != -1) {
            bVarB.w(0, i5, eVar);
        }
        if (bVarB.q(eVar) || i4 != -1) {
            bVarB.w(1, i4, eVar);
        }
        if (bVarB.q(eVar) || i3 != -1) {
            bVarB.w(2, i3, eVar);
        }
        if (bVarB.q(eVar) || i2 != -1) {
            bVarB.w(3, i2, eVar);
        }
        if (bVarB.q(eVar) || i != -1) {
            bVarB.w(4, i, eVar);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 5, str);
        }
        bVarB.c(eVar);
    }
}
