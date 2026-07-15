package ebk.data.entities.models.gdpr2;

import java.util.Map;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n0 implements kotlinx.serialization.internal.b0 {
    public static final n0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        n0 n0Var = new n0();
        a = n0Var;
        b1 b1Var = new b1("ebk.data.entities.models.gdpr2.Gdpr2VendorList", n0Var, 6);
        b1Var.k("purposes", false);
        b1Var.k("specialPurposes", false);
        b1Var.k("features", false);
        b1Var.k("specialFeatures", false);
        b1Var.k("vendors", false);
        b1Var.k("dataCategories", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = p0.g;
        return new kotlinx.serialization.b[]{hVarArr[0].getValue(), hVarArr[1].getValue(), hVarArr[2].getValue(), hVarArr[3].getValue(), hVarArr[4].getValue(), hVarArr[5].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = p0.g;
        boolean z = true;
        int i = 0;
        Map map = null;
        Map map2 = null;
        Map map3 = null;
        Map map4 = null;
        Map map5 = null;
        Map map6 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    map = (Map) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), map);
                    i |= 1;
                    break;
                case 1:
                    map2 = (Map) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), map2);
                    i |= 2;
                    break;
                case 2:
                    map3 = (Map) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), map3);
                    i |= 4;
                    break;
                case 3:
                    map4 = (Map) aVarB.D(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), map4);
                    i |= 8;
                    break;
                case 4:
                    map5 = (Map) aVarB.D(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), map5);
                    i |= 16;
                    break;
                case 5:
                    map6 = (Map) aVarB.D(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), map6);
                    i |= 32;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new p0(i, map, map2, map3, map4, map5, map6);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        p0 p0Var = (p0) obj;
        p0Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = p0.g;
        kotlinx.serialization.b bVar = (kotlinx.serialization.b) hVarArr[0].getValue();
        Map map = p0Var.a;
        Map map2 = p0Var.f;
        bVarB.g(eVar, 0, bVar, map);
        bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), p0Var.b);
        bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), p0Var.c);
        bVarB.g(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), p0Var.d);
        bVarB.g(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), p0Var.e);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(map2, kotlin.collections.h0.a)) {
            bVarB.g(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), map2);
        }
        bVarB.c(eVar);
    }
}
