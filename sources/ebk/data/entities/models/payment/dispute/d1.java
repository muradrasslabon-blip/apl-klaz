package ebk.data.entities.models.payment.dispute;

import com.adjust.sdk.plugin.AdjustSociomantic;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d1 implements kotlinx.serialization.internal.b0 {
    public static final d1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        d1 d1Var = new d1();
        a = d1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.dispute.DrcDisputeTimelineResponse.DrcTimelineDisputeInfo", d1Var, 6);
        b1Var.k(AdjustSociomantic.SCMDescription, true);
        b1Var.k("images", true);
        b1Var.k("subType", true);
        b1Var.k("subTypeLocalizedDescription", true);
        b1Var.k("typeLocalizedDescription", true);
        b1Var.k("type", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = i1.g;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, hVarArr[1].getValue(), o1Var, o1Var, o1Var, hVarArr[5].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = i1.g;
        boolean z = true;
        int i = 0;
        String strM = null;
        List list = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        r1 r1Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = aVarB.m(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    list = (List) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
                    i |= 2;
                    break;
                case 2:
                    strM2 = aVarB.m(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strM3 = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    strM4 = aVarB.m(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    r1Var = (r1) aVarB.D(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), r1Var);
                    i |= 32;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new i1(i, strM, list, strM2, strM3, strM4, r1Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        i1 i1Var = (i1) obj;
        i1Var.getClass();
        r1 r1Var = i1Var.f;
        String str = i1Var.e;
        String str2 = i1Var.d;
        String str3 = i1Var.c;
        List list = i1Var.b;
        String str4 = i1Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = i1.g;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str4, "")) {
            bVarB.B(eVar, 0, str4);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 2, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 3, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 4, str);
        }
        if (bVarB.q(eVar) || r1Var != r1.UNKNOWN) {
            bVarB.g(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), r1Var);
        }
        bVarB.c(eVar);
    }
}
