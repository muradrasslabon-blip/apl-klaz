package ebk.data.entities.models.gdpr2;

import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class y implements kotlinx.serialization.internal.b0 {
    public static final y a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        y yVar = new y();
        a = yVar;
        b1 b1Var = new b1("ebk.data.entities.models.gdpr2.Gdpr2Interaction", yVar, 6);
        b1Var.k("encodedConsentString", false);
        b1Var.k("platform", false);
        b1Var.k("deviceId", false);
        b1Var.k("userId", false);
        b1Var.k("abTestGroups", false);
        b1Var.k("clientVersion", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var, o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = aVarB.m(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    strM2 = aVarB.m(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    strM3 = aVarB.m(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strM4 = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    strM5 = aVarB.m(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    strM6 = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new a0(i, strM, strM2, strM3, strM4, strM5, strM6);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        a0 a0Var = (a0) obj;
        a0Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.B(eVar, 0, a0Var.a);
        bVarB.B(eVar, 1, a0Var.b);
        bVarB.B(eVar, 2, a0Var.c);
        bVarB.B(eVar, 3, a0Var.d);
        bVarB.B(eVar, 4, a0Var.e);
        bVarB.B(eVar, 5, a0Var.f);
        bVarB.c(eVar);
    }
}
