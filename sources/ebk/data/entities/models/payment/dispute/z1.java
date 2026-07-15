package ebk.data.entities.models.payment.dispute;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z1 implements kotlinx.serialization.internal.b0 {
    public static final z1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        z1 z1Var = new z1();
        a = z1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.dispute.GetDisputesResponse", z1Var, 2);
        b1Var.k("openDisputes", true);
        b1Var.k("closedDisputes", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{y.a, b0.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        a0 a0Var = null;
        d0 d0Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                a0Var = (a0) aVarB.D(eVar, 0, y.a, a0Var);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                d0Var = (d0) aVarB.D(eVar, 1, b0.a, d0Var);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new b2(i, a0Var, d0Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        b2 b2Var = (b2) obj;
        b2Var.getClass();
        d0 d0Var = b2Var.b;
        a0 a0Var = b2Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(a0Var, new a0())) {
            bVarB.g(eVar, 0, y.a, a0Var);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(d0Var, new d0())) {
            bVarB.g(eVar, 1, b0.a, d0Var);
        }
        bVarB.c(eVar);
    }
}
