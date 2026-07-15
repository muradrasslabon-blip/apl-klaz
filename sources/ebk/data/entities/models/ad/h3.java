package ebk.data.entities.models.ad;

import ebk.data.entities.models.search.SearchModel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h3 implements kotlinx.serialization.internal.b0 {
    public static final h3 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        h3 h3Var = new h3();
        a = h3Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.EnrichmentJson", h3Var, 4);
        b1Var.k("enrichmentPossible", true);
        b1Var.k("searchModel", true);
        b1Var.k("totalNumberOfAds", true);
        b1Var.k("ad", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{kotlinx.serialization.internal.g.a, ebk.data.entities.models.search.k.a, kotlinx.serialization.internal.j0.a, j3.e[3].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = j3.e;
        boolean z = true;
        int i = 0;
        boolean zX = false;
        int iK = 0;
        SearchModel searchModel = null;
        List list = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                zX = aVarB.x(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                searchModel = (SearchModel) aVarB.D(eVar, 1, ebk.data.entities.models.search.k.a, searchModel);
                i |= 2;
            } else if (iN == 2) {
                iK = aVarB.k(eVar, 2);
                i |= 4;
            } else {
                if (iN != 3) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                list = (List) aVarB.D(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), list);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new j3(i, zX, searchModel, iK, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        j3 j3Var = (j3) obj;
        j3Var.getClass();
        List list = j3Var.d;
        int i = j3Var.c;
        SearchModel searchModel = j3Var.b;
        boolean z = j3Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = j3.e;
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 0, z);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(searchModel, new SearchModel(null, null, 0, null, 0, null, null, null, null, false, null, null, 524287))) {
            bVarB.g(eVar, 1, ebk.data.entities.models.search.k.a, searchModel);
        }
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(2, i, eVar);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
