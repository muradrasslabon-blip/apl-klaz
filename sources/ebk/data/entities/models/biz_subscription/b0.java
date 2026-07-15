package ebk.data.entities.models.biz_subscription;

import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b0 implements kotlinx.serialization.internal.b0 {
    public static final b0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        b0 b0Var = new b0();
        a = b0Var;
        b1 b1Var = new b1("ebk.data.entities.models.biz_subscription.EligibilityResponse", b0Var, 5);
        b1Var.k("isCatPro", true);
        b1Var.k("canBookFreeTrial", true);
        b1Var.k("canBookPro", true);
        b1Var.k("canUpgradeToPro", true);
        b1Var.k("canBookMbo", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{gVar, gVar, gVar, gVar, gVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        boolean zX = false;
        boolean zX2 = false;
        boolean zX3 = false;
        boolean zX4 = false;
        boolean zX5 = false;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                zX = aVarB.x(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                zX2 = aVarB.x(eVar, 1);
                i |= 2;
            } else if (iN == 2) {
                zX3 = aVarB.x(eVar, 2);
                i |= 4;
            } else if (iN == 3) {
                zX4 = aVarB.x(eVar, 3);
                i |= 8;
            } else {
                if (iN != 4) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                zX5 = aVarB.x(eVar, 4);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new d0(i, zX, zX2, zX3, zX4, zX5);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        d0 d0Var = (d0) obj;
        d0Var.getClass();
        boolean z = d0Var.e;
        boolean z2 = d0Var.d;
        boolean z3 = d0Var.c;
        boolean z4 = d0Var.b;
        boolean z5 = d0Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || z5) {
            bVarB.z(eVar, 0, z5);
        }
        if (bVarB.q(eVar) || z4) {
            bVarB.z(eVar, 1, z4);
        }
        if (bVarB.q(eVar) || z3) {
            bVarB.z(eVar, 2, z3);
        }
        if (bVarB.q(eVar) || z2) {
            bVarB.z(eVar, 3, z2);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 4, z);
        }
        bVarB.c(eVar);
    }
}
