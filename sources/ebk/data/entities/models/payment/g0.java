package ebk.data.entities.models.payment;

import ebk.util.payment.google_pay.entity.PaymentDataResponse;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g0 implements kotlinx.serialization.internal.b0 {
    public static final g0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        g0 g0Var = new g0();
        a = g0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.GooglePayTransactionInformation", g0Var, 2);
        b1Var.k("assuranceDetails", true);
        b1Var.k("paymentTokenData", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{ebk.util.payment.google_pay.entity.d0.a, kotlinx.serialization.internal.o1.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        PaymentDataResponse.PaymentMethodData.AssuranceDetails assuranceDetails = null;
        String strM = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                assuranceDetails = (PaymentDataResponse.PaymentMethodData.AssuranceDetails) aVarB.D(eVar, 0, ebk.util.payment.google_pay.entity.d0.a, assuranceDetails);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                strM = aVarB.m(eVar, 1);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new i0(i, assuranceDetails, strM);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        i0 i0Var = (i0) obj;
        i0Var.getClass();
        String str = i0Var.b;
        PaymentDataResponse.PaymentMethodData.AssuranceDetails assuranceDetails = i0Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(assuranceDetails, new PaymentDataResponse.PaymentMethodData.AssuranceDetails(false, false))) {
            bVarB.g(eVar, 0, ebk.util.payment.google_pay.entity.d0.a, assuranceDetails);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 1, str);
        }
        bVarB.c(eVar);
    }
}
