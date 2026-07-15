package ebk.data.entities.models.payment.dispute;

import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements kotlinx.serialization.internal.b0 {
    public static final j a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        j jVar = new j();
        a = jVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.dispute.AspTransitionRequest", jVar, 12);
        b1Var.k("type", false);
        b1Var.k("message", true);
        b1Var.k(EContextPaymentMethod.FIRST_NAME, true);
        b1Var.k(EContextPaymentMethod.LAST_NAME, true);
        b1Var.k("addressAddition", true);
        b1Var.k("street", true);
        b1Var.k("houseNumber", true);
        b1Var.k("zip", true);
        b1Var.k("city", true);
        b1Var.k("addressId", true);
        b1Var.k("carrier", true);
        b1Var.k("trackingNumber", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = l.m;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{hVarArr[0].getValue(), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[10].getValue()), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        boolean z;
        m2 m2Var;
        String str;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = l.m;
        String str2 = null;
        r2 r2Var = null;
        String str3 = null;
        String str4 = null;
        boolean z2 = true;
        String str5 = null;
        int i = 0;
        m2 m2Var2 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        while (z2) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    str = str2;
                    z2 = false;
                    str2 = str;
                    break;
                case 0:
                    str = str2;
                    m2Var2 = (m2) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), m2Var2);
                    i |= 1;
                    z2 = z2;
                    str2 = str;
                    break;
                case 1:
                    z = z2;
                    m2Var = m2Var2;
                    str6 = (String) aVarB.A(eVar, 1, kotlinx.serialization.internal.o1.a, str6);
                    i |= 2;
                    z2 = z;
                    m2Var2 = m2Var;
                    break;
                case 2:
                    z = z2;
                    m2Var = m2Var2;
                    str7 = (String) aVarB.A(eVar, 2, kotlinx.serialization.internal.o1.a, str7);
                    i |= 4;
                    z2 = z;
                    m2Var2 = m2Var;
                    break;
                case 3:
                    z = z2;
                    m2Var = m2Var2;
                    str8 = (String) aVarB.A(eVar, 3, kotlinx.serialization.internal.o1.a, str8);
                    i |= 8;
                    z2 = z;
                    m2Var2 = m2Var;
                    break;
                case 4:
                    z = z2;
                    m2Var = m2Var2;
                    str9 = (String) aVarB.A(eVar, 4, kotlinx.serialization.internal.o1.a, str9);
                    i |= 16;
                    z2 = z;
                    m2Var2 = m2Var;
                    break;
                case 5:
                    z = z2;
                    m2Var = m2Var2;
                    str10 = (String) aVarB.A(eVar, 5, kotlinx.serialization.internal.o1.a, str10);
                    i |= 32;
                    z2 = z;
                    m2Var2 = m2Var;
                    break;
                case 6:
                    z = z2;
                    m2Var = m2Var2;
                    str11 = (String) aVarB.A(eVar, 6, kotlinx.serialization.internal.o1.a, str11);
                    i |= 64;
                    z2 = z;
                    m2Var2 = m2Var;
                    break;
                case 7:
                    z = z2;
                    m2Var = m2Var2;
                    str5 = (String) aVarB.A(eVar, 7, kotlinx.serialization.internal.o1.a, str5);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    z2 = z;
                    m2Var2 = m2Var;
                    break;
                case 8:
                    z = z2;
                    m2Var = m2Var2;
                    str4 = (String) aVarB.A(eVar, 8, kotlinx.serialization.internal.o1.a, str4);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    z2 = z;
                    m2Var2 = m2Var;
                    break;
                case 9:
                    z = z2;
                    m2Var = m2Var2;
                    str3 = (String) aVarB.A(eVar, 9, kotlinx.serialization.internal.o1.a, str3);
                    i |= 512;
                    z2 = z;
                    m2Var2 = m2Var;
                    break;
                case 10:
                    z = z2;
                    m2Var = m2Var2;
                    r2Var = (r2) aVarB.A(eVar, 10, (kotlinx.serialization.b) hVarArr[10].getValue(), r2Var);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    z2 = z;
                    m2Var2 = m2Var;
                    break;
                case 11:
                    z = z2;
                    m2Var = m2Var2;
                    str2 = (String) aVarB.A(eVar, 11, kotlinx.serialization.internal.o1.a, str2);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    z2 = z;
                    m2Var2 = m2Var;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new l(i, m2Var2, str6, str7, str8, str9, str10, str11, str5, str4, str3, r2Var, str2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        l lVar = (l) obj;
        lVar.getClass();
        String str = lVar.l;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = l.m;
        kotlinx.serialization.b bVar = (kotlinx.serialization.b) hVarArr[0].getValue();
        m2 m2Var = lVar.a;
        r2 r2Var = lVar.k;
        String str2 = lVar.j;
        String str3 = lVar.i;
        String str4 = lVar.h;
        String str5 = lVar.g;
        String str6 = lVar.f;
        String str7 = lVar.e;
        String str8 = lVar.d;
        String str9 = lVar.c;
        String str10 = lVar.b;
        bVarB.g(eVar, 0, bVar, m2Var);
        if (bVarB.q(eVar) || str10 != null) {
            bVarB.k(eVar, 1, kotlinx.serialization.internal.o1.a, str10);
        }
        if (bVarB.q(eVar) || str9 != null) {
            bVarB.k(eVar, 2, kotlinx.serialization.internal.o1.a, str9);
        }
        if (bVarB.q(eVar) || str8 != null) {
            bVarB.k(eVar, 3, kotlinx.serialization.internal.o1.a, str8);
        }
        if (bVarB.q(eVar) || str7 != null) {
            bVarB.k(eVar, 4, kotlinx.serialization.internal.o1.a, str7);
        }
        if (bVarB.q(eVar) || str6 != null) {
            bVarB.k(eVar, 5, kotlinx.serialization.internal.o1.a, str6);
        }
        if (bVarB.q(eVar) || str5 != null) {
            bVarB.k(eVar, 6, kotlinx.serialization.internal.o1.a, str5);
        }
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 7, kotlinx.serialization.internal.o1.a, str4);
        }
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 8, kotlinx.serialization.internal.o1.a, str3);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 9, kotlinx.serialization.internal.o1.a, str2);
        }
        if (bVarB.q(eVar) || r2Var != null) {
            bVarB.k(eVar, 10, (kotlinx.serialization.b) hVarArr[10].getValue(), r2Var);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 11, kotlinx.serialization.internal.o1.a, str);
        }
        bVarB.c(eVar);
    }
}
