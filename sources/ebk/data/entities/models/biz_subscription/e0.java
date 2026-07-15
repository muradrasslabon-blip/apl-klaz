package ebk.data.entities.models.biz_subscription;

import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e0 implements kotlinx.serialization.internal.b0 {
    public static final e0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        e0 e0Var = new e0();
        a = e0Var;
        b1 b1Var = new b1("ebk.data.entities.models.biz_subscription.Excess", e0Var, 3);
        b1Var.k("type", true);
        b1Var.k("exceedsQuotaLimit", true);
        b1Var.k("exceedsPriceLimit", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{g0.d[0].getValue(), gVar, gVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = g0.d;
        boolean z = true;
        int i = 0;
        boolean zX = false;
        boolean zX2 = false;
        i0 i0Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                i0Var = (i0) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), i0Var);
                i |= 1;
            } else if (iN == 1) {
                zX = aVarB.x(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                zX2 = aVarB.x(eVar, 2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new g0(i, i0Var, zX, zX2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        g0 g0Var = (g0) obj;
        g0Var.getClass();
        boolean z = g0Var.c;
        boolean z2 = g0Var.b;
        i0 i0Var = g0Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = g0.d;
        if (bVarB.q(eVar) || i0Var != i0.UNKNOWN) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), i0Var);
        }
        if (bVarB.q(eVar) || z2) {
            bVarB.z(eVar, 1, z2);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 2, z);
        }
        bVarB.c(eVar);
    }
}
