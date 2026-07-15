package ebk.ui.payment.dispute.timeline.state;

import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l0 implements kotlinx.serialization.internal.b0 {
    public static final l0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        l0 l0Var = new l0();
        a = l0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.ui.payment.dispute.timeline.state.TimelineEventContext.AspRrSellerAcceptedBuyer", l0Var, 10);
        b1Var.k("type", true);
        b1Var.k("returnDeadline", true);
        b1Var.k("addressSuffix", true);
        b1Var.k("streetName", true);
        b1Var.k("houseNumber", true);
        b1Var.k("zipCode", true);
        b1Var.k("city", true);
        b1Var.k(EContextPaymentMethod.FIRST_NAME, true);
        b1Var.k(EContextPaymentMethod.LAST_NAME, true);
        b1Var.k("daysToReturn", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{n0.k[0].getValue(), o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, kotlinx.serialization.internal.j0.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = n0.k;
        boolean z = true;
        int i = 0;
        int iK = 0;
        ebk.data.entities.models.payment.dispute.v1 v1Var = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        String strM8 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    v1Var = (ebk.data.entities.models.payment.dispute.v1) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), v1Var);
                    i |= 1;
                    break;
                case 1:
                    strM = aVarB.m(eVar, 1);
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
                    strM6 = aVarB.m(eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    strM7 = aVarB.m(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    strM8 = aVarB.m(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                case 9:
                    iK = aVarB.k(eVar, 9);
                    i |= 512;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new n0(i, v1Var, strM, strM2, strM3, strM4, strM5, strM6, strM7, strM8, iK);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        n0 n0Var = (n0) obj;
        n0Var.getClass();
        int i = n0Var.j;
        String str = n0Var.i;
        String str2 = n0Var.h;
        String str3 = n0Var.g;
        String str4 = n0Var.f;
        String str5 = n0Var.e;
        String str6 = n0Var.d;
        String str7 = n0Var.c;
        String str8 = n0Var.b;
        ebk.data.entities.models.payment.dispute.v1 v1Var = n0Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = n0.k;
        if (bVarB.q(eVar) || v1Var != ebk.data.entities.models.payment.dispute.v1.ASP_RR_SELLER_ACCEPTED_BUYER) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), v1Var);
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
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 8, str);
        }
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(9, i, eVar);
        }
        bVarB.c(eVar);
    }
}
