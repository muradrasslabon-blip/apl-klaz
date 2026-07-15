package ebk.data.entities.models.product_safety;

import androidx.transition.l0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;
import kotlinx.serialization.internal.p0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements b0 {
    public static final m a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        m mVar = new m();
        a = mVar;
        b1 b1Var = new b1("ebk.data.entities.models.product_safety.ProductSafetyFile", mVar, 5);
        b1Var.k("key", false);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, false);
        b1Var.k("size", false);
        b1Var.k("url", false);
        b1Var.k("type", false);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = o.f;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, p0.a, o1Var, hVarArr[4].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = o.f;
        int i = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        p pVar = null;
        long jG = 0;
        boolean z = true;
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
                jG = aVarB.g(eVar, 2);
                i |= 4;
            } else if (iN == 3) {
                strM3 = aVarB.m(eVar, 3);
                i |= 8;
            } else {
                if (iN != 4) {
                    l0.e(iN);
                    return null;
                }
                pVar = (p) aVarB.D(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), pVar);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new o(i, strM, strM2, jG, strM3, pVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        o oVar = (o) obj;
        oVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = o.f;
        bVarB.B(eVar, 0, oVar.a);
        bVarB.B(eVar, 1, oVar.b);
        bVarB.E(eVar, 2, oVar.c);
        bVarB.B(eVar, 3, oVar.d);
        bVarB.g(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), oVar.e);
        bVarB.c(eVar);
    }
}
