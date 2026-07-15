package ebk.data.entities.models.customer_support;

import androidx.transition.l0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements b0 {
    public static final m a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        m mVar = new m();
        a = mVar;
        b1 b1Var = new b1("ebk.data.entities.models.customer_support.CustomerSupportData", mVar, 2);
        b1Var.k("type", true);
        b1Var.k("hierarchy", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(s.a), io.ktor.utils.io.charsets.b.d(p.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        u uVar = null;
        r rVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                uVar = (u) aVarB.A(eVar, 0, s.a, uVar);
                i |= 1;
            } else {
                if (iN != 1) {
                    l0.e(iN);
                    return null;
                }
                rVar = (r) aVarB.A(eVar, 1, p.a, rVar);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new o(i, uVar, rVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        o oVar = (o) obj;
        oVar.getClass();
        r rVar = oVar.b;
        u uVar = oVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || uVar != null) {
            bVarB.k(eVar, 0, s.a, uVar);
        }
        if (bVarB.q(eVar) || rVar != null) {
            bVarB.k(eVar, 1, p.a, rVar);
        }
        bVarB.c(eVar);
    }
}
