package ebk.data.entities.models.payment;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s2 implements kotlinx.serialization.internal.b0 {
    public static final s2 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        s2 s2Var = new s2();
        a = s2Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.PaymentNegotiationConfirmCheckoutRequestBody", s2Var, 8);
        b1Var.k("checkoutToken", false);
        b1Var.k("shippingAddressId", false);
        b1Var.k("paymentMethod", false);
        b1Var.k("returnUrlType", false);
        b1Var.k("invoiceAddressId", false);
        b1Var.k("klarnaTransactionInformation", true);
        b1Var.k("googlePayTransactionInformation", true);
        b1Var.k("buyNowSource", false);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = u2.i;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var, o1Var, io.ktor.utils.io.charsets.b.d(c2.a), io.ktor.utils.io.charsets.b.d(g0.a), hVarArr[7].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = u2.i;
        Object obj = null;
        boolean z = true;
        i6 i6Var = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        e2 e2Var = null;
        i0 i0Var = null;
        int i = 0;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strM = aVarB.m(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    strM2 = aVarB.m(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    strM3 = aVarB.m(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strM4 = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    strM5 = aVarB.m(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    e2Var = (e2) aVarB.A(eVar, 5, c2.a, e2Var);
                    i |= 32;
                    break;
                case 6:
                    i0Var = (i0) aVarB.A(eVar, 6, g0.a, i0Var);
                    i |= 64;
                    break;
                case 7:
                    i6Var = (i6) aVarB.D(eVar, 7, (kotlinx.serialization.b) hVarArr[7].getValue(), i6Var);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new u2(i, strM, strM2, strM3, strM4, strM5, e2Var, i0Var, i6Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        u2 u2Var = (u2) obj;
        u2Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = u2.i;
        String str = u2Var.a;
        i0 i0Var = u2Var.g;
        e2 e2Var = u2Var.f;
        bVarB.B(eVar, 0, str);
        bVarB.B(eVar, 1, u2Var.b);
        bVarB.B(eVar, 2, u2Var.c);
        bVarB.B(eVar, 3, u2Var.d);
        bVarB.B(eVar, 4, u2Var.e);
        if (bVarB.q(eVar) || e2Var != null) {
            bVarB.k(eVar, 5, c2.a, e2Var);
        }
        if (bVarB.q(eVar) || i0Var != null) {
            bVarB.k(eVar, 6, g0.a, i0Var);
        }
        bVarB.g(eVar, 7, (kotlinx.serialization.b) hVarArr[7].getValue(), u2Var.h);
        bVarB.c(eVar);
    }
}
