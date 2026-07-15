package ebk.data.entities.models.payment;

import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j0 implements kotlinx.serialization.internal.b0 {
    public static final j0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        j0 j0Var = new j0();
        a = j0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.PaymentAddress", j0Var, 11);
        b1Var.k("addressId", true);
        b1Var.k("addressSuffix", true);
        b1Var.k("city", true);
        b1Var.k(EContextPaymentMethod.FIRST_NAME, true);
        b1Var.k("houseNumber", true);
        b1Var.k(EContextPaymentMethod.LAST_NAME, true);
        b1Var.k("streetName", true);
        b1Var.k("zipCode", true);
        b1Var.k("isVerified", true);
        b1Var.k("salutation", true);
        b1Var.k("tag", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = PaymentAddress.l;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, kotlinx.serialization.internal.g.a, o1Var, hVarArr[10].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = PaymentAddress.l;
        Object obj = null;
        boolean z = true;
        List list = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        String strM8 = null;
        String strM9 = null;
        int i = 0;
        boolean zX = false;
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
                    strM6 = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    strM7 = aVarB.m(eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    strM8 = aVarB.m(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    zX = aVarB.x(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                case 9:
                    strM9 = aVarB.m(eVar, 9);
                    i |= 512;
                    break;
                case 10:
                    list = (List) aVarB.D(eVar, 10, (kotlinx.serialization.b) hVarArr[10].getValue(), list);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new PaymentAddress(i, strM, strM2, strM3, strM4, strM5, strM6, strM7, strM8, zX, strM9, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        PaymentAddress paymentAddress = (PaymentAddress) obj;
        paymentAddress.getClass();
        List list = paymentAddress.k;
        String str = paymentAddress.j;
        boolean z = paymentAddress.i;
        String str2 = paymentAddress.h;
        String str3 = paymentAddress.g;
        String str4 = paymentAddress.f;
        String str5 = paymentAddress.e;
        String str6 = paymentAddress.d;
        String str7 = paymentAddress.c;
        String str8 = paymentAddress.b;
        String str9 = paymentAddress.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = PaymentAddress.l;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str9, "")) {
            bVarB.B(eVar, 0, str9);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str8, "")) {
            bVarB.B(eVar, 1, str8);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str7, "")) {
            bVarB.B(eVar, 2, str7);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str6, "")) {
            bVarB.B(eVar, 3, str6);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str5, "")) {
            bVarB.B(eVar, 4, str5);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str4, "")) {
            bVarB.B(eVar, 5, str4);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 6, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 7, str2);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 8, z);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 9, str);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 10, (kotlinx.serialization.b) hVarArr[10].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
