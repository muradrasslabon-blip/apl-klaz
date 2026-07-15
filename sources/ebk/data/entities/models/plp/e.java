package ebk.data.entities.models.plp;

import androidx.transition.l0;
import java.util.List;
import kotlin.collections.g0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements b0 {
    public static final e a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        e eVar = new e();
        a = eVar;
        b1 b1Var = new b1("ebk.data.entities.models.plp.PlpUpgradeProduct", eVar, 3);
        b1Var.k("id", true);
        b1Var.k("tier", false);
        b1Var.k("plans", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = g.d;
        return new kotlinx.serialization.b[]{hVarArr[0].getValue(), o.a, hVarArr[2].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = g.d;
        boolean z = true;
        int i = 0;
        ebk.data.entities.models.user_profile.i iVar = null;
        q qVar = null;
        List list = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                iVar = (ebk.data.entities.models.user_profile.i) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), iVar);
                i |= 1;
            } else if (iN == 1) {
                qVar = (q) aVarB.D(eVar, 1, o.a, qVar);
                i |= 2;
            } else {
                if (iN != 2) {
                    l0.e(iN);
                    return null;
                }
                list = (List) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new g(i, iVar, qVar, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        g gVar = (g) obj;
        gVar.getClass();
        ebk.data.entities.models.user_profile.i iVar = gVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = g.d;
        if (bVarB.q(eVar) || iVar != ebk.data.entities.models.user_profile.i.NO_AD_QUOTA_PRODUCT) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), iVar);
        }
        o oVar = o.a;
        q qVar = gVar.b;
        List list = gVar.c;
        bVarB.g(eVar, 1, oVar, qVar);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, g0.a)) {
            bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
