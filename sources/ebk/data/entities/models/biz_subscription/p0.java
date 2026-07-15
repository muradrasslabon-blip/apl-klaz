package ebk.data.entities.models.biz_subscription;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p0 implements kotlinx.serialization.internal.b0 {
    public static final p0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        p0 p0Var = new p0();
        a = p0Var;
        b1 b1Var = new b1("ebk.data.entities.models.biz_subscription.SubscriptionBooking", p0Var, 9);
        b1Var.k("id", true);
        b1Var.k("userId", true);
        b1Var.k("bizAccountId", true);
        b1Var.k("productType", true);
        b1Var.k("tier", true);
        b1Var.k("status", true);
        b1Var.k("startDate", true);
        b1Var.k("endDate", true);
        b1Var.k("salesTechId", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = r0.j;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[4].getValue()), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = r0.j;
        String str = null;
        boolean z = true;
        String str2 = null;
        int i = 0;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        s0 s0Var = null;
        String str7 = null;
        String str8 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str3 = (String) aVarB.A(eVar, 0, o1.a, str3);
                    i |= 1;
                    break;
                case 1:
                    str4 = (String) aVarB.A(eVar, 1, o1.a, str4);
                    i |= 2;
                    break;
                case 2:
                    str5 = (String) aVarB.A(eVar, 2, o1.a, str5);
                    i |= 4;
                    break;
                case 3:
                    str6 = (String) aVarB.A(eVar, 3, o1.a, str6);
                    i |= 8;
                    break;
                case 4:
                    s0Var = (s0) aVarB.A(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), s0Var);
                    i |= 16;
                    break;
                case 5:
                    str7 = (String) aVarB.A(eVar, 5, o1.a, str7);
                    i |= 32;
                    break;
                case 6:
                    str8 = (String) aVarB.A(eVar, 6, o1.a, str8);
                    i |= 64;
                    break;
                case 7:
                    str2 = (String) aVarB.A(eVar, 7, o1.a, str2);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    str = (String) aVarB.A(eVar, 8, o1.a, str);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new r0(i, str3, str4, str5, str6, s0Var, str7, str8, str2, str);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        r0 r0Var = (r0) obj;
        r0Var.getClass();
        String str = r0Var.i;
        String str2 = r0Var.h;
        String str3 = r0Var.g;
        String str4 = r0Var.f;
        s0 s0Var = r0Var.e;
        String str5 = r0Var.d;
        String str6 = r0Var.c;
        String str7 = r0Var.b;
        String str8 = r0Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = r0.j;
        if (bVarB.q(eVar) || str8 != null) {
            bVarB.k(eVar, 0, o1.a, str8);
        }
        if (bVarB.q(eVar) || str7 != null) {
            bVarB.k(eVar, 1, o1.a, str7);
        }
        if (bVarB.q(eVar) || str6 != null) {
            bVarB.k(eVar, 2, o1.a, str6);
        }
        if (bVarB.q(eVar) || str5 != null) {
            bVarB.k(eVar, 3, o1.a, str5);
        }
        if (bVarB.q(eVar) || s0Var != null) {
            bVarB.k(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), s0Var);
        }
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 5, o1.a, str4);
        }
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 6, o1.a, str3);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 7, o1.a, str2);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 8, o1.a, str);
        }
        bVarB.c(eVar);
    }
}
