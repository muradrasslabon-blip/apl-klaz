package ebk.data.entities.models.remote_configs;

import androidx.transition.l0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.g;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements b0 {
    public static final d a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        d dVar = new d();
        a = dVar;
        b1 b1Var = new b1("ebk.data.entities.models.remote_configs.ProSurveyMonkeyRemoteConfig", dVar, 5);
        b1Var.k("isActive", false);
        b1Var.k("surveyMonkeyId", false);
        b1Var.k("isNonSubscriberEligible", false);
        b1Var.k("bannerTitle", false);
        b1Var.k("bannerDescription", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        g gVar = g.a;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{gVar, o1Var, gVar, o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        boolean zX = false;
        boolean zX2 = false;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                zX = aVarB.x(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                strM = aVarB.m(eVar, 1);
                i |= 2;
            } else if (iN == 2) {
                zX2 = aVarB.x(eVar, 2);
                i |= 4;
            } else if (iN == 3) {
                strM2 = aVarB.m(eVar, 3);
                i |= 8;
            } else {
                if (iN != 4) {
                    l0.e(iN);
                    return null;
                }
                strM3 = aVarB.m(eVar, 4);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new f(i, strM, strM2, strM3, zX, zX2);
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
        bVarB.z(eVar, 0, fVar.a);
        bVarB.B(eVar, 1, fVar.b);
        bVarB.z(eVar, 2, fVar.c);
        bVarB.B(eVar, 3, fVar.d);
        bVarB.B(eVar, 4, fVar.e);
        bVarB.c(eVar);
    }
}
