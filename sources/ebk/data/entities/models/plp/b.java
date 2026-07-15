package ebk.data.entities.models.plp;

import androidx.transition.l0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements b0 {
    public static final b a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        b bVar = new b();
        a = bVar;
        b1 b1Var = new b1("ebk.data.entities.models.plp.PlpUpgradePlan", bVar, 4);
        b1Var.k("id", false);
        b1Var.k("liveAdQuota", false);
        b1Var.k("priceTotalInCents", false);
        b1Var.k("availability", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = d.e;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, j0.a, o1Var, hVarArr[3].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = d.e;
        boolean z = true;
        int i = 0;
        int iK = 0;
        String strM = null;
        String strM2 = null;
        a aVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                iK = aVarB.k(eVar, 1);
                i |= 2;
            } else if (iN == 2) {
                strM2 = aVarB.m(eVar, 2);
                i |= 4;
            } else {
                if (iN != 3) {
                    l0.e(iN);
                    return null;
                }
                aVar = (a) aVarB.D(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), aVar);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new d(i, strM, iK, strM2, aVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        d dVar2 = (d) obj;
        dVar2.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = d.e;
        String str = dVar2.a;
        a aVar = dVar2.d;
        bVarB.B(eVar, 0, str);
        bVarB.w(1, dVar2.b, eVar);
        bVarB.B(eVar, 2, dVar2.c);
        if (bVarB.q(eVar) || aVar != a.NOT_AVAILABLE) {
            bVarB.g(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), aVar);
        }
        bVarB.c(eVar);
    }
}
