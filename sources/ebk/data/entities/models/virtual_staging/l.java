package ebk.data.entities.models.virtual_staging;

import androidx.transition.l0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements b0 {
    public static final l a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        l lVar = new l();
        a = lVar;
        b1 b1Var = new b1("ebk.data.entities.models.virtual_staging.VirtualStyleData", lVar, 2);
        b1Var.k("originalUrl", false);
        b1Var.k("styledImages", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{o1.a, VirtualStyleData.c[1].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = VirtualStyleData.c;
        boolean z = true;
        int i = 0;
        String strM = null;
        kotlinx.collections.immutable.b bVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else {
                if (iN != 1) {
                    l0.e(iN);
                    return null;
                }
                bVar = (kotlinx.collections.immutable.b) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), bVar);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new VirtualStyleData(i, strM, bVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        VirtualStyleData virtualStyleData = (VirtualStyleData) obj;
        virtualStyleData.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = VirtualStyleData.c;
        String str = virtualStyleData.a;
        kotlinx.collections.immutable.b bVar = virtualStyleData.b;
        bVarB.B(eVar, 0, str);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(bVar, kotlinx.collections.immutable.implementations.immutableList.g.b)) {
            bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), bVar);
        }
        bVarB.c(eVar);
    }
}
