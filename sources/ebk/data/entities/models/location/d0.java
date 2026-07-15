package ebk.data.entities.models.location;

import androidx.transition.l0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d0 implements kotlinx.serialization.internal.b0 {
    public static final d0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        d0 d0Var = new d0();
        a = d0Var;
        b1 b1Var = new b1("ebk.data.entities.models.location.SelectedLocation", d0Var, 3);
        b1Var.k("location", true);
        b1Var.k("addedRadius", true);
        b1Var.k("useLocationIdOnly", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(a.a), j0.a, io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.g.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        int iK = 0;
        EbkLocation ebkLocation = null;
        Boolean bool = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                ebkLocation = (EbkLocation) aVarB.A(eVar, 0, a.a, ebkLocation);
                i |= 1;
            } else if (iN == 1) {
                iK = aVarB.k(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    l0.e(iN);
                    return null;
                }
                bool = (Boolean) aVarB.A(eVar, 2, kotlinx.serialization.internal.g.a, bool);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new SelectedLocation(i, ebkLocation, iK, bool);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        SelectedLocation selectedLocation = (SelectedLocation) obj;
        selectedLocation.getClass();
        Boolean bool = selectedLocation.c;
        int i = selectedLocation.b;
        EbkLocation ebkLocation = selectedLocation.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(ebkLocation, ebk.util.location.a.a)) {
            bVarB.k(eVar, 0, a.a, ebkLocation);
        }
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(1, i, eVar);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(bool, Boolean.TRUE)) {
            bVarB.k(eVar, 2, kotlinx.serialization.internal.g.a, bool);
        }
        bVarB.c(eVar);
    }
}
