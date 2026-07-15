package ebk.data.entities.models.ad.pro_quota;

import androidx.transition.l0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements kotlinx.serialization.internal.b0 {
    public static final d a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        d dVar = new d();
        a = dVar;
        b1 b1Var = new b1("ebk.data.entities.models.ad.pro_quota.ProQuotaDetails", dVar, 4);
        b1Var.k("isCatPro", true);
        b1Var.k("subProductType", true);
        b1Var.k("categoryCluster", true);
        b1Var.k("quotaUsageAccounts", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{kotlinx.serialization.internal.g.a, io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) f.e[1].getValue()), io.ktor.utils.io.charsets.b.d(o1.a), io.ktor.utils.io.charsets.b.d(m.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = f.e;
        boolean z = true;
        int i = 0;
        boolean zX = false;
        z zVar = null;
        String str = null;
        o oVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                zX = aVarB.x(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                zVar = (z) aVarB.A(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), zVar);
                i |= 2;
            } else if (iN == 2) {
                str = (String) aVarB.A(eVar, 2, o1.a, str);
                i |= 4;
            } else {
                if (iN != 3) {
                    l0.e(iN);
                    return null;
                }
                oVar = (o) aVarB.A(eVar, 3, m.a, oVar);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new f(i, zX, zVar, str, oVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        o oVar = fVar.d;
        String str = fVar.c;
        z zVar = fVar.b;
        boolean z = fVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = f.e;
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 0, z);
        }
        if (bVarB.q(eVar) || zVar != null) {
            bVarB.k(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), zVar);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 2, o1.a, str);
        }
        if (bVarB.q(eVar) || oVar != null) {
            bVarB.k(eVar, 3, m.a, oVar);
        }
        bVarB.c(eVar);
    }
}
