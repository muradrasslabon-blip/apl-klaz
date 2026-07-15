package ebk.data.entities.models.payment.dispute;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j1 implements kotlinx.serialization.internal.b0 {
    public static final j1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        j1 j1Var = new j1();
        a = j1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.dispute.DrcDisputeTimelineResponse.DrcTimelineEvent", j1Var, 5);
        b1Var.k("context", true);
        b1Var.k("enabled", true);
        b1Var.k("timestamp", true);
        b1Var.k("transitionId", true);
        b1Var.k("type", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = o1.f;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{l1.a, kotlinx.serialization.internal.g.a, o1Var, o1Var, hVarArr[4].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = o1.f;
        boolean z = true;
        int i = 0;
        boolean zX = false;
        n1 n1Var = null;
        String strM = null;
        String strM2 = null;
        v1 v1Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                n1Var = (n1) aVarB.D(eVar, 0, l1.a, n1Var);
                i |= 1;
            } else if (iN == 1) {
                zX = aVarB.x(eVar, 1);
                i |= 2;
            } else if (iN == 2) {
                strM = aVarB.m(eVar, 2);
                i |= 4;
            } else if (iN == 3) {
                strM2 = aVarB.m(eVar, 3);
                i |= 8;
            } else {
                if (iN != 4) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                v1Var = (v1) aVarB.D(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), v1Var);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new o1(i, n1Var, zX, strM, strM2, v1Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        o1 o1Var = (o1) obj;
        o1Var.getClass();
        v1 v1Var = o1Var.e;
        String str = o1Var.d;
        String str2 = o1Var.c;
        boolean z = o1Var.b;
        n1 n1Var = o1Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = o1.f;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(n1Var, new n1(null, null, null, null, null, null, null, null, null, 536870911))) {
            bVarB.g(eVar, 0, l1.a, n1Var);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 1, z);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 2, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 3, str);
        }
        if (bVarB.q(eVar) || v1Var != v1.UNKNOWN) {
            bVarB.g(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), v1Var);
        }
        bVarB.c(eVar);
    }
}
