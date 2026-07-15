package ebk.data.entities.models.places;

import androidx.transition.l0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements b0 {
    public static final m a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        m mVar = new m();
        a = mVar;
        b1 b1Var = new b1("ebk.data.entities.models.places.Property", mVar, 4);
        b1Var.k("locationId", true);
        b1Var.k("locationName", true);
        b1Var.k("street", true);
        b1Var.k("place", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(v.a);
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, bVarD};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        x xVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                strM2 = aVarB.m(eVar, 1);
                i |= 2;
            } else if (iN == 2) {
                strM3 = aVarB.m(eVar, 2);
                i |= 4;
            } else {
                if (iN != 3) {
                    l0.e(iN);
                    return null;
                }
                xVar = (x) aVarB.A(eVar, 3, v.a, xVar);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new o(i, strM, strM2, strM3, xVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        o oVar = (o) obj;
        oVar.getClass();
        x xVar = oVar.d;
        String str = oVar.c;
        String str2 = oVar.b;
        String str3 = oVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 0, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 1, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 2, str);
        }
        if (bVarB.q(eVar) || xVar != null) {
            bVarB.k(eVar, 3, v.a, xVar);
        }
        bVarB.c(eVar);
    }
}
