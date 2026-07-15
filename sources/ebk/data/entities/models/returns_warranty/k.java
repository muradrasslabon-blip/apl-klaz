package ebk.data.entities.models.returns_warranty;

import androidx.transition.l0;
import java.util.List;
import kotlin.collections.g0;
import kotlin.jvm.internal.n;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements b0 {
    public static final k a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        k kVar = new k();
        a = kVar;
        b1 b1Var = new b1("ebk.data.entities.models.returns_warranty.ReturnsRevocationProfile", kVar, 2);
        b1Var.k("returnPolicy", true);
        b1Var.k("documents", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(b.a), m.c[1].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = m.c;
        boolean z = true;
        int i = 0;
        d dVar = null;
        List list = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                dVar = (d) aVarB.A(eVar, 0, b.a, dVar);
                i |= 1;
            } else {
                if (iN != 1) {
                    l0.e(iN);
                    return null;
                }
                list = (List) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new m(i, dVar, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        m mVar = (m) obj;
        mVar.getClass();
        List list = mVar.b;
        d dVar2 = mVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = m.c;
        if (bVarB.q(eVar) || dVar2 != null) {
            bVarB.k(eVar, 0, b.a, dVar2);
        }
        if (bVarB.q(eVar) || !n.d(list, g0.a)) {
            bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
