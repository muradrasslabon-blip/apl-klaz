package ebk.util.payment.google_pay.entity;

import ebk.util.payment.google_pay.entity.PaymentDataResponse;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class z implements kotlinx.serialization.internal.b0 {
    public static final z a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        z zVar = new z();
        a = zVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.util.payment.google_pay.entity.PaymentDataResponse", zVar, 3);
        b1Var.k("apiVersion", true);
        b1Var.k("apiVersionMinor", true);
        b1Var.k("paymentMethodData", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.j0 j0Var = kotlinx.serialization.internal.j0.a;
        return new kotlinx.serialization.b[]{j0Var, j0Var, c0.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        int iK = 0;
        int iK2 = 0;
        PaymentDataResponse.PaymentMethodData paymentMethodData = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                iK = aVarB.k(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                iK2 = aVarB.k(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                paymentMethodData = (PaymentDataResponse.PaymentMethodData) aVarB.D(eVar, 2, c0.a, paymentMethodData);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new PaymentDataResponse(i, iK, iK2, paymentMethodData);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        PaymentDataResponse paymentDataResponse = (PaymentDataResponse) obj;
        paymentDataResponse.getClass();
        PaymentDataResponse.PaymentMethodData paymentMethodData = paymentDataResponse.c;
        int i = paymentDataResponse.b;
        int i2 = paymentDataResponse.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || i2 != 0) {
            bVarB.w(0, i2, eVar);
        }
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(1, i, eVar);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(paymentMethodData, new PaymentDataResponse.PaymentMethodData())) {
            bVarB.g(eVar, 2, c0.a, paymentMethodData);
        }
        bVarB.c(eVar);
    }
}
