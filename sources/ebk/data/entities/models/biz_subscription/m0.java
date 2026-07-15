package ebk.data.entities.models.biz_subscription;

import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m0 implements kotlinx.serialization.internal.b0 {
    public static final m0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        m0 m0Var = new m0();
        a = m0Var;
        b1 b1Var = new b1("ebk.data.entities.models.biz_subscription.PostAdValidation", m0Var, 2);
        b1Var.k("event", true);
        b1Var.k("display", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1.a), io.ktor.utils.io.charsets.b.d(ebk.data.entities.models.ad.pro_quota.w.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        ebk.data.entities.models.ad.pro_quota.y yVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                str = (String) aVarB.A(eVar, 0, o1.a, str);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                yVar = (ebk.data.entities.models.ad.pro_quota.y) aVarB.A(eVar, 1, ebk.data.entities.models.ad.pro_quota.w.a, yVar);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new o0(i, str, yVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        o0 o0Var = (o0) obj;
        o0Var.getClass();
        ebk.data.entities.models.ad.pro_quota.y yVar = o0Var.b;
        String str = o0Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 0, o1.a, str);
        }
        if (bVarB.q(eVar) || yVar != null) {
            bVarB.k(eVar, 1, ebk.data.entities.models.ad.pro_quota.w.a, yVar);
        }
        bVarB.c(eVar);
    }
}
