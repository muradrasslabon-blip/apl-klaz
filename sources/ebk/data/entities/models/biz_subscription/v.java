package ebk.data.entities.models.biz_subscription;

import java.util.List;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v implements kotlinx.serialization.internal.b0 {
    public static final v a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        v vVar = new v();
        a = vVar;
        b1 b1Var = new b1("ebk.data.entities.models.biz_subscription.CategoryClusterProducts", vVar, 3);
        b1Var.k("categoryCluster", true);
        b1Var.k("tierProducts", true);
        b1Var.k("maxActiveValues", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = x.d;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[0].getValue()), hVarArr[1].getValue(), hVarArr[2].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = x.d;
        boolean z = true;
        int i = 0;
        u uVar = null;
        List list = null;
        List list2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                uVar = (u) aVarB.A(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), uVar);
                i |= 1;
            } else if (iN == 1) {
                list = (List) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                list2 = (List) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new x(i, uVar, list, list2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        x xVar = (x) obj;
        xVar.getClass();
        List list = xVar.c;
        List list2 = xVar.b;
        u uVar = xVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = x.d;
        if (bVarB.q(eVar) || uVar != null) {
            bVarB.k(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), uVar);
        }
        boolean zQ = bVarB.q(eVar);
        kotlin.collections.g0 g0Var = kotlin.collections.g0.a;
        if (zQ || !kotlin.jvm.internal.n.d(list2, g0Var)) {
            bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, g0Var)) {
            bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
