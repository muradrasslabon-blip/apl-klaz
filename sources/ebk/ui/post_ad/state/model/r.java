package ebk.ui.post_ad.state.model;

import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class r implements kotlinx.serialization.internal.b0 {
    public static final r a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        r rVar = new r();
        a = rVar;
        b1 b1Var = new b1("ebk.ui.post_ad.state.model.PostAdBuyNowState", rVar, 3);
        b1Var.k("isKycBannerVisible", false);
        b1Var.k("oppTcText", false);
        b1Var.k("showBuyNowSelectionMissingError", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{gVar, ebk.data.entities.responses.postAdBuyNowOptions.c.a, gVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        boolean zX = false;
        boolean zX2 = false;
        ebk.data.entities.responses.postAdBuyNowOptions.h hVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                zX = aVarB.x(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                hVar = (ebk.data.entities.responses.postAdBuyNowOptions.h) aVarB.D(eVar, 1, ebk.data.entities.responses.postAdBuyNowOptions.c.a, hVar);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                zX2 = aVarB.x(eVar, 2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new t(i, zX, hVar, zX2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        t tVar = (t) obj;
        tVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.z(eVar, 0, tVar.a);
        bVarB.g(eVar, 1, ebk.data.entities.responses.postAdBuyNowOptions.c.a, tVar.b);
        bVarB.z(eVar, 2, tVar.c);
        bVarB.c(eVar);
    }
}
