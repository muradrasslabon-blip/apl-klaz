package ebk.ui.payment.dispute.timeline.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t implements kotlinx.serialization.internal.b0 {
    public static final t a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        t tVar = new t();
        a = tVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.ui.payment.dispute.timeline.state.TimelineEventContext.AspOfferTimedOutBuyer", tVar, 4);
        b1Var.k("type", true);
        b1Var.k("daysWithNoAnswerFromSeller", true);
        b1Var.k("daysToEscalate", true);
        b1Var.k("escalationDeadline", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.p0 p0Var = kotlinx.serialization.internal.p0.a;
        return new kotlinx.serialization.b[]{v.e[0].getValue(), p0Var, p0Var, kotlinx.serialization.internal.o1.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = v.e;
        int i = 0;
        ebk.data.entities.models.payment.dispute.v1 v1Var = null;
        String strM = null;
        long jG = 0;
        long jG2 = 0;
        boolean z = true;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                v1Var = (ebk.data.entities.models.payment.dispute.v1) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), v1Var);
                i |= 1;
            } else if (iN == 1) {
                jG = aVarB.g(eVar, 1);
                i |= 2;
            } else if (iN == 2) {
                jG2 = aVarB.g(eVar, 2);
                i |= 4;
            } else {
                if (iN != 3) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                strM = aVarB.m(eVar, 3);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new v(i, v1Var, jG, jG2, strM);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        v vVar = (v) obj;
        vVar.getClass();
        String str = vVar.d;
        long j = vVar.c;
        long j2 = vVar.b;
        ebk.data.entities.models.payment.dispute.v1 v1Var = vVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = v.e;
        if (bVarB.q(eVar) || v1Var != ebk.data.entities.models.payment.dispute.v1.ASP_OFFER_TIMED_OUT_BUYER) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), v1Var);
        }
        if (bVarB.q(eVar) || j2 != 0) {
            bVarB.E(eVar, 1, j2);
        }
        if (bVarB.q(eVar) || j != 0) {
            bVarB.E(eVar, 2, j);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 3, str);
        }
        bVarB.c(eVar);
    }
}
