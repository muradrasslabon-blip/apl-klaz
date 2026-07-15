package ebk.data.entities.models.payment.dispute;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k0 implements kotlinx.serialization.internal.b0 {
    public static final k0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        k0 k0Var = new k0();
        a = k0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.dispute.DisputeTransitionRequest", k0Var, 9);
        b1Var.k("type", false);
        b1Var.k("sourcePlatform", true);
        b1Var.k("resolutionReasonId", true);
        b1Var.k("agentId", true);
        b1Var.k("splitAmountForBuyerInEuroCents", true);
        b1Var.k("splitAmountForSellerInEuroCents", true);
        b1Var.k("courtesyAmountForBuyerInEuroCents", true);
        b1Var.k("escalationImages", true);
        b1Var.k("escalationDescription", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = m0.j;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        kotlinx.serialization.internal.p0 p0Var = kotlinx.serialization.internal.p0.a;
        return new kotlinx.serialization.b[]{hVarArr[0].getValue(), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.j0.a), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(p0Var), io.ktor.utils.io.charsets.b.d(p0Var), io.ktor.utils.io.charsets.b.d(p0Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[7].getValue()), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = m0.j;
        String str = null;
        boolean z = true;
        List list = null;
        int i = 0;
        o0 o0Var = null;
        String str2 = null;
        Integer num = null;
        String str3 = null;
        Long l = null;
        Long l2 = null;
        Long l3 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    o0Var = (o0) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), o0Var);
                    i |= 1;
                    break;
                case 1:
                    str2 = (String) aVarB.A(eVar, 1, kotlinx.serialization.internal.o1.a, str2);
                    i |= 2;
                    break;
                case 2:
                    num = (Integer) aVarB.A(eVar, 2, kotlinx.serialization.internal.j0.a, num);
                    i |= 4;
                    break;
                case 3:
                    str3 = (String) aVarB.A(eVar, 3, kotlinx.serialization.internal.o1.a, str3);
                    i |= 8;
                    break;
                case 4:
                    l = (Long) aVarB.A(eVar, 4, kotlinx.serialization.internal.p0.a, l);
                    i |= 16;
                    break;
                case 5:
                    l2 = (Long) aVarB.A(eVar, 5, kotlinx.serialization.internal.p0.a, l2);
                    i |= 32;
                    break;
                case 6:
                    l3 = (Long) aVarB.A(eVar, 6, kotlinx.serialization.internal.p0.a, l3);
                    i |= 64;
                    break;
                case 7:
                    list = (List) aVarB.A(eVar, 7, (kotlinx.serialization.b) hVarArr[7].getValue(), list);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    str = (String) aVarB.A(eVar, 8, kotlinx.serialization.internal.o1.a, str);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new m0(i, o0Var, str2, num, str3, l, l2, l3, list, str);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        m0 m0Var = (m0) obj;
        m0Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = m0.j;
        kotlinx.serialization.b bVar = (kotlinx.serialization.b) hVarArr[0].getValue();
        o0 o0Var = m0Var.a;
        String str = m0Var.i;
        List list = m0Var.h;
        Long l = m0Var.g;
        Long l2 = m0Var.f;
        Long l3 = m0Var.e;
        String str2 = m0Var.d;
        Integer num = m0Var.c;
        String str3 = m0Var.b;
        bVarB.g(eVar, 0, bVar, o0Var);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "ANDROID")) {
            bVarB.k(eVar, 1, kotlinx.serialization.internal.o1.a, str3);
        }
        if (bVarB.q(eVar) || num != null) {
            bVarB.k(eVar, 2, kotlinx.serialization.internal.j0.a, num);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 3, kotlinx.serialization.internal.o1.a, str2);
        }
        if (bVarB.q(eVar) || l3 != null) {
            bVarB.k(eVar, 4, kotlinx.serialization.internal.p0.a, l3);
        }
        if (bVarB.q(eVar) || l2 != null) {
            bVarB.k(eVar, 5, kotlinx.serialization.internal.p0.a, l2);
        }
        if (bVarB.q(eVar) || l != null) {
            bVarB.k(eVar, 6, kotlinx.serialization.internal.p0.a, l);
        }
        if (bVarB.q(eVar) || list != null) {
            bVarB.k(eVar, 7, (kotlinx.serialization.b) hVarArr[7].getValue(), list);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 8, kotlinx.serialization.internal.o1.a, str);
        }
        bVarB.c(eVar);
    }
}
