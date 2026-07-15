package ebk.data.entities.models.location;

import androidx.transition.l0;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements kotlinx.serialization.internal.b0 {
    public static final f a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        f fVar = new f();
        a = fVar;
        b1 b1Var = new b1("ebk.data.entities.models.location.LocationResponse", fVar, 1);
        b1Var.k("{http://www.ebayclassifiedsgroup.com/schema/location/v1}location", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{h.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        j jVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else {
                if (iN != 0) {
                    l0.e(iN);
                    return null;
                }
                jVar = (j) aVarB.D(eVar, 0, h.a, jVar);
                i = 1;
            }
        }
        aVarB.c(eVar);
        return new k(i, jVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        k kVar = (k) obj;
        kVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.g(eVar, 0, h.a, kVar.a);
        bVarB.c(eVar);
    }
}
