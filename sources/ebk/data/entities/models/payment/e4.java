package ebk.data.entities.models.payment;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e4 implements kotlinx.serialization.internal.b0 {
    public static final e4 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        e4 e4Var = new e4();
        a = e4Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.PaymentOverviewPriceCalculation", e4Var, 9);
        b1Var.k("itemPriceInEuroCent", true);
        b1Var.k("buyerFeeInEuroCent", true);
        b1Var.k("totalInEuroCent", true);
        b1Var.k("shippingCostInEuroCent", true);
        b1Var.k("promotionInEuroCent", true);
        b1Var.k("shippingType", true);
        b1Var.k("carrierId", true);
        b1Var.k("carrierName", true);
        b1Var.k("shippingOptionName", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = g4.j;
        kotlinx.serialization.internal.j0 j0Var = kotlinx.serialization.internal.j0.a;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{j0Var, j0Var, j0Var, j0Var, j0Var, hVarArr[5].getValue(), o1Var, o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = g4.j;
        Object obj = null;
        boolean z = true;
        int i = 0;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        int iK4 = 0;
        int iK5 = 0;
        g6 g6Var = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    continue;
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
                    g6Var = (g6) aVarB.D(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), g6Var);
                    i |= 32;
                    break;
                case 6:
                    strM = aVarB.m(eVar, 6);
                    i |= 64;
                    continue;
                case 7:
                    strM2 = aVarB.m(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    continue;
                case 8:
                    strM3 = aVarB.m(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    continue;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new g4(i, iK, iK2, iK3, iK4, iK5, g6Var, strM, strM2, strM3);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        g4 g4Var = (g4) obj;
        g4Var.getClass();
        String str = g4Var.i;
        String str2 = g4Var.h;
        String str3 = g4Var.g;
        g6 g6Var = g4Var.f;
        int i = g4Var.e;
        int i2 = g4Var.d;
        int i3 = g4Var.c;
        int i4 = g4Var.b;
        int i5 = g4Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = g4.j;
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
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(4, i, eVar);
        }
        if (bVarB.q(eVar) || g6Var != g6.UNKNOWN) {
            bVarB.g(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), g6Var);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 6, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 7, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 8, str);
        }
        bVarB.c(eVar);
    }
}
