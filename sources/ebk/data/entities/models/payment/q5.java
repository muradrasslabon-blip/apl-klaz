package ebk.data.entities.models.payment;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q5 implements kotlinx.serialization.internal.b0 {
    public static final q5 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        q5 q5Var = new q5();
        a = q5Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.PaymentSellerInformationRequirement", q5Var, 7);
        b1Var.k("requirementId", true);
        b1Var.k("type", true);
        b1Var.k("prefilledFirstName", true);
        b1Var.k("prefilledLastName", true);
        b1Var.k("prefilledPhoneNumber", true);
        b1Var.k("phoneVerificationLink", true);
        b1Var.k("advancedVerificationLink", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = PaymentSellerInformationRequirement.h;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{hVarArr[0].getValue(), hVarArr[1].getValue(), o1Var, o1Var, o1Var, o1Var, io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = PaymentSellerInformationRequirement.h;
        Object obj = null;
        boolean z = true;
        int i = 0;
        g2 g2Var = null;
        x6 x6Var = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String str = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    g2Var = (g2) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), g2Var);
                    i |= 1;
                    break;
                case 1:
                    x6Var = (x6) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), x6Var);
                    i |= 2;
                    break;
                case 2:
                    strM = aVarB.m(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strM2 = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    strM3 = aVarB.m(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    strM4 = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    str = (String) aVarB.A(eVar, 6, kotlinx.serialization.internal.o1.a, str);
                    i |= 64;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new PaymentSellerInformationRequirement(i, g2Var, x6Var, strM, strM2, strM3, strM4, str);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        PaymentSellerInformationRequirement paymentSellerInformationRequirement = (PaymentSellerInformationRequirement) obj;
        paymentSellerInformationRequirement.getClass();
        String str = paymentSellerInformationRequirement.g;
        String str2 = paymentSellerInformationRequirement.f;
        String str3 = paymentSellerInformationRequirement.e;
        String str4 = paymentSellerInformationRequirement.d;
        String str5 = paymentSellerInformationRequirement.c;
        x6 x6Var = paymentSellerInformationRequirement.b;
        g2 g2Var = paymentSellerInformationRequirement.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = PaymentSellerInformationRequirement.h;
        if (bVarB.q(eVar) || g2Var != g2.UNKNOWN) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), g2Var);
        }
        if (bVarB.q(eVar) || x6Var != x6.UNKNOWN) {
            bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), x6Var);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str5, "")) {
            bVarB.B(eVar, 2, str5);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str4, "")) {
            bVarB.B(eVar, 3, str4);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 4, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 5, str2);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 6, kotlinx.serialization.internal.o1.a, str);
        }
        bVarB.c(eVar);
    }
}
