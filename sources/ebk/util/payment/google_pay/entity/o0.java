package ebk.util.payment.google_pay.entity;

import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class o0 implements kotlinx.serialization.internal.b0 {
    public static final o0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        o0 o0Var = new o0();
        a = o0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.util.payment.google_pay.entity.PaymentMethod", o0Var, 3);
        b1Var.k("type", false);
        b1Var.k("parameters", false);
        b1Var.k("tokenizationSpecification", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{o1.a, j.a, io.ktor.utils.io.charsets.b.d(f1.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String strM = null;
        l lVar = null;
        h1 h1Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                lVar = (l) aVarB.D(eVar, 1, j.a, lVar);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                h1Var = (h1) aVarB.A(eVar, 2, f1.a, h1Var);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new q0(i, strM, lVar, h1Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        q0 q0Var = (q0) obj;
        q0Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        String str = q0Var.a;
        h1 h1Var = q0Var.c;
        bVarB.B(eVar, 0, str);
        bVarB.g(eVar, 1, j.a, q0Var.b);
        if (bVarB.q(eVar) || h1Var != null) {
            bVarB.k(eVar, 2, f1.a, h1Var);
        }
        bVarB.c(eVar);
    }
}
