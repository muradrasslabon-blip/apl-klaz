package ebk.data.entities.models.plp;

import androidx.transition.l0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements b0 {
    public static final l a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        l lVar = new l();
        a = lVar;
        b1 b1Var = new b1("ebk.data.entities.models.plp.PlpUpgradeStatusResponse", lVar, 1);
        b1Var.k("status", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) n.b[0].getValue())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = n.b;
        boolean z = true;
        int i = 0;
        k kVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else {
                if (iN != 0) {
                    l0.e(iN);
                    return null;
                }
                kVar = (k) aVarB.A(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), kVar);
                i = 1;
            }
        }
        aVarB.c(eVar);
        return new n(i, kVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        n nVar = (n) obj;
        nVar.getClass();
        k kVar = nVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = n.b;
        if (bVarB.q(eVar) || kVar != null) {
            bVarB.k(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), kVar);
        }
        bVarB.c(eVar);
    }
}
