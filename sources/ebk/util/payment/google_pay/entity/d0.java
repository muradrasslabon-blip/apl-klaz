package ebk.util.payment.google_pay.entity;

import ebk.util.payment.google_pay.entity.PaymentDataResponse;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d0 implements kotlinx.serialization.internal.b0 {
    public static final d0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        d0 d0Var = new d0();
        a = d0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.util.payment.google_pay.entity.PaymentDataResponse.PaymentMethodData.AssuranceDetails", d0Var, 2);
        b1Var.k("accountVerified", true);
        b1Var.k("cardHolderAuthenticated", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{gVar, gVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        boolean zX = false;
        boolean zX2 = false;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                zX = aVarB.x(eVar, 0);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                zX2 = aVarB.x(eVar, 1);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new PaymentDataResponse.PaymentMethodData.AssuranceDetails(i, zX, zX2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        PaymentDataResponse.PaymentMethodData.AssuranceDetails assuranceDetails = (PaymentDataResponse.PaymentMethodData.AssuranceDetails) obj;
        assuranceDetails.getClass();
        boolean z = assuranceDetails.b;
        boolean z2 = assuranceDetails.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || z2) {
            bVarB.z(eVar, 0, z2);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 1, z);
        }
        bVarB.c(eVar);
    }
}
