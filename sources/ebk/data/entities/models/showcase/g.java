package ebk.data.entities.models.showcase;

import androidx.transition.l0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements b0 {
    public static final g a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        g gVar = new g();
        a = gVar;
        b1 b1Var = new b1("ebk.data.entities.models.showcase.UserShowcaseAds", gVar, 3);
        b1Var.k("adCount", true);
        b1Var.k("adLimit", true);
        b1Var.k("adWithIds", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        j0 j0Var = j0.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(j.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        Integer num = null;
        Integer num2 = null;
        l lVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                num = (Integer) aVarB.A(eVar, 0, j0.a, num);
                i |= 1;
            } else if (iN == 1) {
                num2 = (Integer) aVarB.A(eVar, 1, j0.a, num2);
                i |= 2;
            } else {
                if (iN != 2) {
                    l0.e(iN);
                    return null;
                }
                lVar = (l) aVarB.A(eVar, 2, j.a, lVar);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new i(i, num, num2, lVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        l lVar = iVar.c;
        Integer num = iVar.b;
        Integer num2 = iVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || num2 != null) {
            bVarB.k(eVar, 0, j0.a, num2);
        }
        if (bVarB.q(eVar) || num != null) {
            bVarB.k(eVar, 1, j0.a, num);
        }
        if (bVarB.q(eVar) || lVar != null) {
            bVarB.k(eVar, 2, j.a, lVar);
        }
        bVarB.c(eVar);
    }
}
