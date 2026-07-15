package ebk.ui.payment.dispute.timeline.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h1 implements kotlinx.serialization.internal.b0 {
    public static final h1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        h1 h1Var = new h1();
        a = h1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.ui.payment.dispute.timeline.state.TimelineEventContext.DisputeCreatedSnadPrioBuyer", h1Var, 2);
        b1Var.k("type", true);
        b1Var.k("responseDeadline", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{j1.c[0].getValue(), kotlinx.serialization.internal.o1.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = j1.c;
        boolean z = true;
        int i = 0;
        ebk.data.entities.models.payment.dispute.v1 v1Var = null;
        String strM = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                v1Var = (ebk.data.entities.models.payment.dispute.v1) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), v1Var);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                strM = aVarB.m(eVar, 1);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new j1(i, v1Var, strM);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        j1 j1Var = (j1) obj;
        j1Var.getClass();
        String str = j1Var.b;
        ebk.data.entities.models.payment.dispute.v1 v1Var = j1Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = j1.c;
        if (bVarB.q(eVar) || v1Var != ebk.data.entities.models.payment.dispute.v1.DISPUTE_CREATED_SNAD_PRIO_BUYER) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), v1Var);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 1, str);
        }
        bVarB.c(eVar);
    }
}
