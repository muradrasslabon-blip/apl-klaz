package ebk.data.entities.models.virtual_staging;

import androidx.transition.l0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements b0 {
    public static final n a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        n nVar = new n();
        a = nVar;
        b1 b1Var = new b1("ebk.data.entities.models.virtual_staging.VirtualStylesCollection", nVar, 1);
        b1Var.k("data", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{VirtualStylesCollection.b[0].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = VirtualStylesCollection.b;
        boolean z = true;
        int i = 0;
        kotlinx.collections.immutable.b bVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else {
                if (iN != 0) {
                    l0.e(iN);
                    return null;
                }
                bVar = (kotlinx.collections.immutable.b) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), bVar);
                i = 1;
            }
        }
        aVarB.c(eVar);
        return new VirtualStylesCollection(i, bVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        VirtualStylesCollection virtualStylesCollection = (VirtualStylesCollection) obj;
        virtualStylesCollection.getClass();
        kotlinx.collections.immutable.b bVar = virtualStylesCollection.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = VirtualStylesCollection.b;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(bVar, kotlinx.collections.immutable.implementations.immutableList.g.b)) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), bVar);
        }
        bVarB.c(eVar);
    }
}
