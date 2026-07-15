package ebk.data.entities.models.biz_subscription;

import java.util.List;
import java.util.Map;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements kotlinx.serialization.internal.b0 {
    public static final l a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        l lVar = new l();
        a = lVar;
        b1 b1Var = new b1("ebk.data.entities.models.biz_subscription.BookFreeTrialCommand", lVar, 4);
        b1Var.k("bizAccount", false);
        b1Var.k("productIds", false);
        b1Var.k("utmData", true);
        b1Var.k("icData", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = n.e;
        return new kotlinx.serialization.b[]{d.a, hVarArr[1].getValue(), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[2].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[3].getValue())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = n.e;
        boolean z = true;
        int i = 0;
        f fVar = null;
        List list = null;
        Map map = null;
        Map map2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                fVar = (f) aVarB.D(eVar, 0, d.a, fVar);
                i |= 1;
            } else if (iN == 1) {
                list = (List) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
                i |= 2;
            } else if (iN == 2) {
                map = (Map) aVarB.A(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), map);
                i |= 4;
            } else {
                if (iN != 3) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                map2 = (Map) aVarB.A(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), map2);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new n(i, fVar, list, map, map2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        n nVar = (n) obj;
        nVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = n.e;
        d dVar2 = d.a;
        f fVar = nVar.a;
        Map map = nVar.d;
        Map map2 = nVar.c;
        bVarB.g(eVar, 0, dVar2, fVar);
        bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), nVar.b);
        if (bVarB.q(eVar) || map2 != null) {
            bVarB.k(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), map2);
        }
        if (bVarB.q(eVar) || map != null) {
            bVarB.k(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), map);
        }
        bVarB.c(eVar);
    }
}
