package ebk.ui.plp.state;

import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class n implements kotlinx.serialization.internal.b0 {
    public static final n a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        n nVar = new n();
        a = nVar;
        b1 b1Var = new b1("ebk.ui.plp.state.ProBookingFormDraft", nVar, 14);
        b1Var.k("companyName", true);
        b1Var.k("street", true);
        b1Var.k("zipCode", true);
        b1Var.k("city", true);
        b1Var.k("selectedCountryIndex", true);
        b1Var.k("salutation", true);
        b1Var.k(EContextPaymentMethod.FIRST_NAME, true);
        b1Var.k(EContextPaymentMethod.LAST_NAME, true);
        b1Var.k("selectedCountryCodeIndex", true);
        b1Var.k("phoneNumber", true);
        b1Var.k("paymentMethod", true);
        b1Var.k("accountHolder", true);
        b1Var.k("iban", true);
        b1Var.k("isFromCompletedTrial", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = p.o;
        o1 o1Var = o1.a;
        kotlinx.serialization.internal.j0 j0Var = kotlinx.serialization.internal.j0.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var, j0Var, io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[5].getValue()), o1Var, o1Var, j0Var, o1Var, hVarArr[10].getValue(), o1Var, o1Var, kotlinx.serialization.internal.g.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = p.o;
        Object obj = null;
        boolean z = true;
        j0 j0Var = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        q0 q0Var = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        String strM8 = null;
        String strM9 = null;
        int i = 0;
        int iK = 0;
        int iK2 = 0;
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
                    iK = aVarB.k(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    q0Var = (q0) aVarB.A(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), q0Var);
                    i |= 32;
                    break;
                case 6:
                    strM5 = aVarB.m(eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    strM6 = aVarB.m(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    iK2 = aVarB.k(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                case 9:
                    strM7 = aVarB.m(eVar, 9);
                    i |= 512;
                    break;
                case 10:
                    j0Var = (j0) aVarB.D(eVar, 10, (kotlinx.serialization.b) hVarArr[10].getValue(), j0Var);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    break;
                case 11:
                    strM8 = aVarB.m(eVar, 11);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    break;
                case 12:
                    strM9 = aVarB.m(eVar, 12);
                    i |= 4096;
                    break;
                case 13:
                    zX = aVarB.x(eVar, 13);
                    i |= 8192;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new p(i, strM, strM2, strM3, strM4, iK, q0Var, strM5, strM6, iK2, strM7, j0Var, strM8, strM9, zX);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0128  */
    @Override // kotlinx.serialization.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void serialize(kotlinx.serialization.encoding.d r19, java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.ui.plp.state.n.serialize(kotlinx.serialization.encoding.d, java.lang.Object):void");
    }
}
