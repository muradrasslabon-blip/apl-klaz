package ebk.data.entities.models.payment;

import com.amazon.device.ads.DtbConstants;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h4 implements kotlinx.serialization.internal.b0 {
    public static final h4 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        h4 h4Var = new h4();
        a = h4Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.PaymentPrepareVerificationUploadData", h4Var, 3);
        b1Var.k("type", false);
        b1Var.k("url", false);
        b1Var.k(DtbConstants.AMZN_BIDDER_TOKEN_KEY, false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                strM2 = aVarB.m(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                strM3 = aVarB.m(eVar, 2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new j4(i, strM, strM2, strM3);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        j4 j4Var = (j4) obj;
        j4Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.B(eVar, 0, j4Var.a);
        bVarB.B(eVar, 1, j4Var.b);
        bVarB.B(eVar, 2, j4Var.c);
        bVarB.c(eVar);
    }
}
