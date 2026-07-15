package ebk.data.mobile_health_metrics;

import androidx.transition.l0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.g;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b0 {
    public static final a a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.data.mobile_health_metrics.HealthPingStartupRequest", aVar, 6);
        b1Var.k("appVersion", false);
        b1Var.k("deviceType", false);
        b1Var.k("deviceBrand", false);
        b1Var.k("androidApiVersion", false);
        b1Var.k("isLoggedIn", false);
        b1Var.k("consent", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, j0.a, g.a, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        int iK = 0;
        boolean zX = false;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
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
                    iK = aVarB.k(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    zX = aVarB.x(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    strM4 = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new c(strM, strM2, strM3, i, strM4, iK, zX);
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
        bVarB.w(3, cVar.d, eVar);
        bVarB.z(eVar, 4, cVar.e);
        bVarB.B(eVar, 5, cVar.f);
        bVarB.c(eVar);
    }
}
