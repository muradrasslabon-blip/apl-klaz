package ebk.data.entities.models.gdpr2;

import com.adjust.sdk.plugin.AdjustSociomantic;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v implements kotlinx.serialization.internal.b0 {
    public static final v a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        v vVar = new v();
        a = vVar;
        b1 b1Var = new b1("ebk.data.entities.models.gdpr2.Gdpr2Feature", vVar, 5);
        b1Var.k("id", false);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, false);
        b1Var.k(AdjustSociomantic.SCMDescription, false);
        b1Var.k("descriptionLegal", true);
        b1Var.k("illustrations", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = x.f;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{kotlinx.serialization.internal.j0.a, o1Var, o1Var, o1Var, hVarArr[4].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = x.f;
        boolean z = true;
        int i = 0;
        int iK = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        List list = null;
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
                    androidx.transition.l0.e(iN);
                    return null;
                }
                list = (List) aVarB.D(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), list);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new x(i, iK, strM, strM2, strM3, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        x xVar = (x) obj;
        xVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = x.f;
        int i = xVar.a;
        List list = xVar.e;
        String str = xVar.d;
        bVarB.w(0, i, eVar);
        bVarB.B(eVar, 1, xVar.b);
        bVarB.B(eVar, 2, xVar.c);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 3, str);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
