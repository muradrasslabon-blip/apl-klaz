package ebk.ui.post_ad.local.drafts;

import ebk.ui.post_ad.entities.i;
import ebk.ui.post_ad.entities.k;
import ebk.ui.post_ad.state.model.j0;
import ebk.ui.post_ad.state.model.l0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements b0 {
    public static final d a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        d dVar = new d();
        a = dVar;
        b1 b1Var = new b1("ebk.ui.post_ad.local.drafts.PostAdLocalDraft", dVar, 2);
        b1Var.k("postingAd", false);
        b1Var.k("userBehavior", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{j0.a, i.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        l0 l0Var = null;
        k kVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                l0Var = (l0) aVarB.D(eVar, 0, j0.a, l0Var);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                kVar = (k) aVarB.D(eVar, 1, i.a, kVar);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new f(i, l0Var, kVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.g(eVar, 0, j0.a, fVar.a);
        bVarB.g(eVar, 1, i.a, fVar.b);
        bVarB.c(eVar);
    }
}
