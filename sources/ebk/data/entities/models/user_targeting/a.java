package ebk.data.entities.models.user_targeting;

import androidx.transition.l0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements kotlinx.serialization.internal.b0 {
    public static final a a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.data.entities.models.user_targeting.SendTargetingNotification", aVar, 4);
        b1Var.k("type", false);
        b1Var.k("message", false);
        b1Var.k("redirectionType", false);
        b1Var.k("adId", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var};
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
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                strM2 = aVarB.m(eVar, 1);
                i |= 2;
            } else if (iN == 2) {
                strM3 = aVarB.m(eVar, 2);
                i |= 4;
            } else {
                if (iN != 3) {
                    l0.e(iN);
                    return null;
                }
                strM4 = aVarB.m(eVar, 3);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new c(strM, strM2, strM3, strM4, i);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.B(eVar, 0, cVar.a);
        bVarB.B(eVar, 1, cVar.b);
        bVarB.B(eVar, 2, cVar.c);
        bVarB.B(eVar, 3, cVar.d);
        bVarB.c(eVar);
    }
}
