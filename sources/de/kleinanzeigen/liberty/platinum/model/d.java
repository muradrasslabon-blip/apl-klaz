package de.kleinanzeigen.liberty.platinum.model;

import androidx.transition.l0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements kotlinx.serialization.internal.b0 {
    public static final d a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        d dVar = new d();
        a = dVar;
        b1 b1Var = new b1("de.kleinanzeigen.liberty.platinum.model.Location", dVar, 3);
        b1Var.k("lat", false);
        b1Var.k("lon", false);
        b1Var.k("radiusInMeter", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.u uVar = kotlinx.serialization.internal.u.a;
        return new kotlinx.serialization.b[]{uVar, uVar, j0.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        int i = 0;
        int iK = 0;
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
            } else if (iN == 1) {
                dC2 = aVarB.C(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    l0.e(iN);
                    return null;
                }
                iK = aVarB.k(eVar, 2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new f(i, dC, dC2, iK);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.D(eVar, 0, fVar.a);
        bVarB.D(eVar, 1, fVar.b);
        bVarB.w(2, fVar.c, eVar);
        bVarB.c(eVar);
    }
}
