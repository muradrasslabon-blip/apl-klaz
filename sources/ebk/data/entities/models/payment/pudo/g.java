package ebk.data.entities.models.payment.pudo;

import androidx.transition.l0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements b0 {
    public static final g a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        g gVar = new g();
        a = gVar;
        b1 b1Var = new b1("ebk.data.entities.models.payment.pudo.PudoCoordinatesResponse", gVar, 2);
        b1Var.k("latitude", false);
        b1Var.k("longitude", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.u uVar = kotlinx.serialization.internal.u.a;
        return new kotlinx.serialization.b[]{uVar, uVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        int i = 0;
        double dC = 0.0d;
        double dC2 = 0.0d;
        boolean z = true;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                dC = aVarB.C(eVar, 0);
                i |= 1;
            } else {
                if (iN != 1) {
                    l0.e(iN);
                    return null;
                }
                dC2 = aVarB.C(eVar, 1);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new i(dC, dC2, i);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.D(eVar, 0, iVar.a);
        bVarB.D(eVar, 1, iVar.b);
        bVarB.c(eVar);
    }
}
