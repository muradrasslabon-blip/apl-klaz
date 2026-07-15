package ebk.data.entities.models.adp;

import androidx.transition.l0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements b0 {
    public static final g a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        g gVar = new g();
        a = gVar;
        b1 b1Var = new b1("ebk.data.entities.models.adp.PlatinumAdInformation", gVar, 3);
        b1Var.k("adDetails", true);
        b1Var.k("advertiserInfo", true);
        b1Var.k("clickOut", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(d.a), io.ktor.utils.io.charsets.b.d(j.a), io.ktor.utils.io.charsets.b.d(o1.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        f fVar = null;
        l lVar = null;
        String str = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                fVar = (f) aVarB.A(eVar, 0, d.a, fVar);
                i |= 1;
            } else if (iN == 1) {
                lVar = (l) aVarB.A(eVar, 1, j.a, lVar);
                i |= 2;
            } else {
                if (iN != 2) {
                    l0.e(iN);
                    return null;
                }
                str = (String) aVarB.A(eVar, 2, o1.a, str);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new i(i, fVar, lVar, str);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        String str = iVar.c;
        l lVar = iVar.b;
        f fVar = iVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || fVar != null) {
            bVarB.k(eVar, 0, d.a, fVar);
        }
        if (bVarB.q(eVar) || lVar != null) {
            bVarB.k(eVar, 1, j.a, lVar);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 2, o1.a, str);
        }
        bVarB.c(eVar);
    }
}
