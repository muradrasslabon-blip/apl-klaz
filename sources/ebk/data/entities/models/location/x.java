package ebk.data.entities.models.location;

import androidx.transition.l0;
import ebk.data.entities.models.o4;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x implements kotlinx.serialization.internal.b0 {
    public static final x a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        x xVar = new x();
        a = xVar;
        b1 b1Var = new b1("ebk.data.entities.models.location.RegionJson", xVar, 1);
        b1Var.k("localized-name", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) z.b[0].getValue())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = z.b;
        boolean z = true;
        int i = 0;
        o4 o4Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else {
                if (iN != 0) {
                    l0.e(iN);
                    return null;
                }
                o4Var = (o4) aVarB.A(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), o4Var);
                i = 1;
            }
        }
        aVarB.c(eVar);
        return new z(i, o4Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        z zVar = (z) obj;
        zVar.getClass();
        o4 o4Var = zVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = z.b;
        if (bVarB.q(eVar) || o4Var != null) {
            bVarB.k(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), o4Var);
        }
        bVarB.c(eVar);
    }
}
