package ebk.data.entities.models.ad.pro_quota;

import androidx.transition.l0;
import java.util.List;
import kotlin.collections.g0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements kotlinx.serialization.internal.b0 {
    public static final j a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        j jVar = new j();
        a = jVar;
        b1 b1Var = new b1("ebk.data.entities.models.ad.pro_quota.QuotaUsage", jVar, 6);
        b1Var.k("categories", true);
        b1Var.k("totalLiveCount", true);
        b1Var.k("totalNewCount", true);
        b1Var.k("totalLivePaidCount", true);
        b1Var.k("totalNewPaidCount", true);
        b1Var.k("totalViewableCount", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        j0 j0Var = j0.a;
        return new kotlinx.serialization.b[]{l.g[0].getValue(), j0Var, j0Var, j0Var, j0Var, j0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = l.g;
        boolean z = true;
        int i = 0;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        int iK4 = 0;
        int iK5 = 0;
        List list = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    list = (List) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
                    i |= 1;
                    break;
                case 1:
                    iK = aVarB.k(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    iK2 = aVarB.k(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    iK3 = aVarB.k(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    iK4 = aVarB.k(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    iK5 = aVarB.k(eVar, 5);
                    i |= 32;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new l(i, list, iK, iK2, iK3, iK4, iK5);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        l lVar = (l) obj;
        lVar.getClass();
        int i = lVar.f;
        int i2 = lVar.e;
        int i3 = lVar.d;
        int i4 = lVar.c;
        int i5 = lVar.b;
        List list = lVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = l.g;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, g0.a)) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
        }
        if (bVarB.q(eVar) || i5 != 0) {
            bVarB.w(1, i5, eVar);
        }
        if (bVarB.q(eVar) || i4 != 0) {
            bVarB.w(2, i4, eVar);
        }
        if (bVarB.q(eVar) || i3 != 0) {
            bVarB.w(3, i3, eVar);
        }
        if (bVarB.q(eVar) || i2 != 0) {
            bVarB.w(4, i2, eVar);
        }
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(5, i, eVar);
        }
        bVarB.c(eVar);
    }
}
