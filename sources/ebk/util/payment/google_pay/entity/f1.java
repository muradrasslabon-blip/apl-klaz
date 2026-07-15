package ebk.util.payment.google_pay.entity;

import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f1 implements kotlinx.serialization.internal.b0 {
    public static final f1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        f1 f1Var = new f1();
        a = f1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.util.payment.google_pay.entity.TokenizationSpecification", f1Var, 2);
        b1Var.k("type", false);
        b1Var.k("parameters", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{o1.a, c1.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String strM = null;
        e1 e1Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                e1Var = (e1) aVarB.D(eVar, 1, c1.a, e1Var);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new h1(i, strM, e1Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        h1 h1Var = (h1) obj;
        h1Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.B(eVar, 0, h1Var.a);
        bVarB.g(eVar, 1, c1.a, h1Var.b);
        bVarB.c(eVar);
    }
}
