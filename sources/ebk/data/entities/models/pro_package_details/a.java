package ebk.data.entities.models.pro_package_details;

import androidx.transition.l0;
import kotlin.jvm.internal.n;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b0 {
    public static final a a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.data.entities.models.pro_package_details.ProFeature", aVar, 3);
        b1Var.k("featureType", true);
        b1Var.k("alreadyUsed", true);
        b1Var.k("packageSize", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        j0 j0Var = j0.a;
        return new kotlinx.serialization.b[]{o1.a, j0Var, j0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        int iK = 0;
        int iK2 = 0;
        String strM = null;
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
        return new ProFeature(i, strM, iK, iK2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        ProFeature proFeature = (ProFeature) obj;
        proFeature.getClass();
        int i = proFeature.c;
        int i2 = proFeature.b;
        String str = proFeature.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !n.d(str, "")) {
            bVarB.B(eVar, 0, str);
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
