package ebk.util.payment.google_pay.entity;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class r0 implements kotlinx.serialization.internal.b0 {
    public static final r0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        r0 r0Var = new r0();
        a = r0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.util.payment.google_pay.entity.PaymentRequest", r0Var, 4);
        b1Var.k("apiVersion", false);
        b1Var.k("apiVersionMinor", false);
        b1Var.k("allowedPaymentMethods", false);
        b1Var.k("existingPaymentMethodRequired", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = t0.e;
        kotlinx.serialization.internal.j0 j0Var = kotlinx.serialization.internal.j0.a;
        return new kotlinx.serialization.b[]{j0Var, j0Var, hVarArr[2].getValue(), io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.g.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = t0.e;
        boolean z = true;
        int i = 0;
        int iK = 0;
        int iK2 = 0;
        List list = null;
        Boolean bool = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                iK = aVarB.k(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                iK2 = aVarB.k(eVar, 1);
                i |= 2;
            } else if (iN == 2) {
                list = (List) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list);
                i |= 4;
            } else {
                if (iN != 3) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                bool = (Boolean) aVarB.A(eVar, 3, kotlinx.serialization.internal.g.a, bool);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new t0(i, iK, iK2, list, bool);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        t0 t0Var = (t0) obj;
        t0Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = t0.e;
        int i = t0Var.a;
        Boolean bool = t0Var.d;
        bVarB.w(0, i, eVar);
        bVarB.w(1, t0Var.b, eVar);
        bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), t0Var.c);
        if (bVarB.q(eVar) || bool != null) {
            bVarB.k(eVar, 3, kotlinx.serialization.internal.g.a, bool);
        }
        bVarB.c(eVar);
    }
}
