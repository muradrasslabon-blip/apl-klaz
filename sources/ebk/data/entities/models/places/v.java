package ebk.data.entities.models.places;

import androidx.transition.l0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;
import kotlinx.serialization.internal.p0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v implements b0 {
    public static final v a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        v vVar = new v();
        a = vVar;
        b1 b1Var = new b1("ebk.data.entities.models.places.ResolveAddressData", vVar, 4);
        b1Var.k("coordinates", true);
        b1Var.k("includingHouseNumber", true);
        b1Var.k("postalCode", true);
        b1Var.k("locationId", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(s.a), io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.g.a), io.ktor.utils.io.charsets.b.d(o1.a), io.ktor.utils.io.charsets.b.d(p0.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        u uVar = null;
        Boolean bool = null;
        String str = null;
        Long l = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                uVar = (u) aVarB.A(eVar, 0, s.a, uVar);
                i |= 1;
            } else if (iN == 1) {
                bool = (Boolean) aVarB.A(eVar, 1, kotlinx.serialization.internal.g.a, bool);
                i |= 2;
            } else if (iN == 2) {
                str = (String) aVarB.A(eVar, 2, o1.a, str);
                i |= 4;
            } else {
                if (iN != 3) {
                    l0.e(iN);
                    return null;
                }
                l = (Long) aVarB.A(eVar, 3, p0.a, l);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new x(i, uVar, bool, str, l);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        x xVar = (x) obj;
        xVar.getClass();
        Long l = xVar.d;
        String str = xVar.c;
        Boolean bool = xVar.b;
        u uVar = xVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || uVar != null) {
            bVarB.k(eVar, 0, s.a, uVar);
        }
        if (bVarB.q(eVar) || bool != null) {
            bVarB.k(eVar, 1, kotlinx.serialization.internal.g.a, bool);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 2, o1.a, str);
        }
        if (bVarB.q(eVar) || l != null) {
            bVarB.k(eVar, 3, p0.a, l);
        }
        bVarB.c(eVar);
    }
}
