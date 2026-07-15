package ebk.data.entities.models.ad.pro_quota;

import androidx.transition.l0;
import java.util.List;
import kotlin.collections.g0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements kotlinx.serialization.internal.b0 {
    public static final g a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        g gVar = new g();
        a = gVar;
        b1 b1Var = new b1("ebk.data.entities.models.ad.pro_quota.QuotaAllowance", gVar, 3);
        b1Var.k("categories", true);
        b1Var.k("totalLiveCount", true);
        b1Var.k("totalNewCount", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        j0 j0Var = j0.a;
        return new kotlinx.serialization.b[]{i.d[0].getValue(), j0Var, j0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = i.d;
        boolean z = true;
        int i = 0;
        int iK = 0;
        int iK2 = 0;
        List list = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                list = (List) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
                i |= 1;
            } else if (iN == 1) {
                iK = aVarB.k(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    l0.e(iN);
                    return null;
                }
                iK2 = aVarB.k(eVar, 2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new i(i, iK, iK2, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        int i = iVar.c;
        int i2 = iVar.b;
        List list = iVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = i.d;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, g0.a)) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
        }
        if (bVarB.q(eVar) || i2 != 0) {
            bVarB.w(1, i2, eVar);
        }
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(2, i, eVar);
        }
        bVarB.c(eVar);
    }
}
