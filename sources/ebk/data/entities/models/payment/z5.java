package ebk.data.entities.models.payment;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z5 implements kotlinx.serialization.internal.b0 {
    public static final z5 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        z5 z5Var = new z5();
        a = z5Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.PaymentShippingLabelCheckout", z5Var, 10);
        b1Var.k("shippingAddressAsString", true);
        b1Var.k("sendingAddress", true);
        b1Var.k("shippingOptionName", true);
        b1Var.k("shippingOptionDescription", true);
        b1Var.k("carrierName", true);
        b1Var.k("carrierId", true);
        b1Var.k("liabilityLimitInEuroCent", true);
        b1Var.k("shippingCostInEuroCent", true);
        b1Var.k("shippingPaymentFlow", true);
        b1Var.k("createLabelInfoText", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(j0.a);
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        kotlinx.serialization.internal.j0 j0Var = kotlinx.serialization.internal.j0.a;
        return new kotlinx.serialization.b[]{o1Var, bVarD, o1Var, o1Var, o1Var, o1Var, j0Var, j0Var, q6.e, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        Object obj = null;
        boolean z = true;
        o7 o7Var = null;
        String strM = null;
        PaymentAddress paymentAddress = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        int i = 0;
        int iK = 0;
        int iK2 = 0;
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
                    paymentAddress = (PaymentAddress) aVarB.A(eVar, 1, j0.a, paymentAddress);
                    i |= 2;
                    break;
                case 2:
                    strM2 = aVarB.m(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strM3 = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    strM4 = aVarB.m(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    strM5 = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    iK = aVarB.k(eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    iK2 = aVarB.k(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    o7Var = (o7) aVarB.D(eVar, 8, q6.e, o7Var);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                case 9:
                    strM6 = aVarB.m(eVar, 9);
                    i |= 512;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new b6(i, strM, paymentAddress, strM2, strM3, strM4, strM5, iK, iK2, o7Var, strM6);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        b6 b6Var = (b6) obj;
        b6Var.getClass();
        String str = b6Var.j;
        o7 o7Var = b6Var.i;
        int i = b6Var.h;
        int i2 = b6Var.g;
        String str2 = b6Var.f;
        String str3 = b6Var.e;
        String str4 = b6Var.d;
        String str5 = b6Var.c;
        PaymentAddress paymentAddress = b6Var.b;
        String str6 = b6Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str6, "")) {
            bVarB.B(eVar, 0, str6);
        }
        if (bVarB.q(eVar) || paymentAddress != null) {
            bVarB.k(eVar, 1, j0.a, paymentAddress);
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
        if (bVarB.q(eVar) || i2 != -1) {
            bVarB.w(6, i2, eVar);
        }
        if (bVarB.q(eVar) || i != -1) {
            bVarB.w(7, i, eVar);
        }
        if (bVarB.q(eVar) || o7Var != o7.MANUAL) {
            bVarB.g(eVar, 8, q6.e, o7Var);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 9, str);
        }
        bVarB.c(eVar);
    }
}
