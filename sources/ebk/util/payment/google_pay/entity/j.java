package ebk.util.payment.google_pay.entity;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j implements kotlinx.serialization.internal.b0 {
    public static final j a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        j jVar = new j();
        a = jVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.util.payment.google_pay.entity.CardParameters", jVar, 7);
        b1Var.k("allowedAuthMethods", false);
        b1Var.k("allowedCardNetworks", false);
        b1Var.k("billingAddressRequired", true);
        b1Var.k("billingAddressParameters", true);
        b1Var.k("allowCreditCards", true);
        b1Var.k("allowPrepaidCards", true);
        b1Var.k("assuranceDetailsRequired", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = l.h;
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{hVarArr[0].getValue(), hVarArr[1].getValue(), io.ktor.utils.io.charsets.b.d(gVar), io.ktor.utils.io.charsets.b.d(h.a), io.ktor.utils.io.charsets.b.d(gVar), io.ktor.utils.io.charsets.b.d(gVar), io.ktor.utils.io.charsets.b.d(gVar)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = l.h;
        Object obj = null;
        boolean z = true;
        int i = 0;
        List list = null;
        List list2 = null;
        Boolean bool = null;
        BillingAddressParameters billingAddressParameters = null;
        Boolean bool2 = null;
        Boolean bool3 = null;
        Boolean bool4 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    list = (List) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
                    i |= 1;
                    break;
                case 1:
                    list2 = (List) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list2);
                    i |= 2;
                    break;
                case 2:
                    bool = (Boolean) aVarB.A(eVar, 2, kotlinx.serialization.internal.g.a, bool);
                    i |= 4;
                    break;
                case 3:
                    billingAddressParameters = (BillingAddressParameters) aVarB.A(eVar, 3, h.a, billingAddressParameters);
                    i |= 8;
                    break;
                case 4:
                    bool2 = (Boolean) aVarB.A(eVar, 4, kotlinx.serialization.internal.g.a, bool2);
                    i |= 16;
                    break;
                case 5:
                    bool3 = (Boolean) aVarB.A(eVar, 5, kotlinx.serialization.internal.g.a, bool3);
                    i |= 32;
                    break;
                case 6:
                    bool4 = (Boolean) aVarB.A(eVar, 6, kotlinx.serialization.internal.g.a, bool4);
                    i |= 64;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new l(i, list, list2, bool, billingAddressParameters, bool2, bool3, bool4);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        l lVar = (l) obj;
        lVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = l.h;
        kotlinx.serialization.b bVar = (kotlinx.serialization.b) hVarArr[0].getValue();
        List list = lVar.a;
        Boolean bool = lVar.g;
        Boolean bool2 = lVar.f;
        Boolean bool3 = lVar.e;
        BillingAddressParameters billingAddressParameters = lVar.d;
        Boolean bool4 = lVar.c;
        bVarB.g(eVar, 0, bVar, list);
        bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), lVar.b);
        if (bVarB.q(eVar) || bool4 != null) {
            bVarB.k(eVar, 2, kotlinx.serialization.internal.g.a, bool4);
        }
        if (bVarB.q(eVar) || billingAddressParameters != null) {
            bVarB.k(eVar, 3, h.a, billingAddressParameters);
        }
        if (bVarB.q(eVar) || bool3 != null) {
            bVarB.k(eVar, 4, kotlinx.serialization.internal.g.a, bool3);
        }
        if (bVarB.q(eVar) || bool2 != null) {
            bVarB.k(eVar, 5, kotlinx.serialization.internal.g.a, bool2);
        }
        if (bVarB.q(eVar) || bool != null) {
            bVarB.k(eVar, 6, kotlinx.serialization.internal.g.a, bool);
        }
        bVarB.c(eVar);
    }
}
