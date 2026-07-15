package de.kleinanzeigen.liberty.liberty_configuration;

import androidx.transition.l0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements b0 {
    public static final k a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        k kVar = new k();
        a = kVar;
        b1 b1Var = new b1("de.kleinanzeigen.liberty.liberty_configuration.SlotSettings", kVar, 5);
        b1Var.k("position", false);
        b1Var.k("positionName", false);
        b1Var.k("settingsId", false);
        b1Var.k("trackingCode", false);
        b1Var.k("backfill", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{j0.a, o1Var, o1Var, o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        int iK = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                iK = aVarB.k(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                strM = aVarB.m(eVar, 1);
                i |= 2;
            } else if (iN == 2) {
                strM2 = aVarB.m(eVar, 2);
                i |= 4;
            } else if (iN == 3) {
                strM3 = aVarB.m(eVar, 3);
                i |= 8;
            } else {
                if (iN != 4) {
                    l0.e(iN);
                    return null;
                }
                strM4 = aVarB.m(eVar, 4);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new m(i, iK, strM, strM2, strM3, strM4);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        m mVar = (m) obj;
        mVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.w(0, mVar.a, eVar);
        bVarB.B(eVar, 1, mVar.b);
        bVarB.B(eVar, 2, mVar.c);
        bVarB.B(eVar, 3, mVar.d);
        bVarB.B(eVar, 4, mVar.e);
        bVarB.c(eVar);
    }
}
