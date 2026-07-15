package ebk.data.entities.models.payment;

import com.amazon.device.ads.DtbConstants;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class y2 implements kotlinx.serialization.internal.b0 {
    public static final y2 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        y2 y2Var = new y2();
        a = y2Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.PaymentNegotiationInitiateOfferRequestBody", y2Var, 4);
        b1Var.k(DtbConstants.AMZN_BIDDER_TOKEN_KEY, false);
        b1Var.k("offerSource", true);
        b1Var.k("contactName", false);
        b1Var.k("messageText", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = a3.e;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, hVarArr[1].getValue(), o1Var, io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = a3.e;
        boolean z = true;
        int i = 0;
        String strM = null;
        i6 i6Var = null;
        String strM2 = null;
        String str = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                i6Var = (i6) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), i6Var);
                i |= 2;
            } else if (iN == 2) {
                strM2 = aVarB.m(eVar, 2);
                i |= 4;
            } else {
                if (iN != 3) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                str = (String) aVarB.A(eVar, 3, kotlinx.serialization.internal.o1.a, str);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new a3(i, strM, i6Var, strM2, str);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        a3 a3Var = (a3) obj;
        a3Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = a3.e;
        String str = a3Var.a;
        String str2 = a3Var.d;
        i6 i6Var = a3Var.b;
        bVarB.B(eVar, 0, str);
        if (bVarB.q(eVar) || i6Var != i6.UNKNOWN) {
            bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), i6Var);
        }
        bVarB.B(eVar, 2, a3Var.c);
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 3, kotlinx.serialization.internal.o1.a, str2);
        }
        bVarB.c(eVar);
    }
}
