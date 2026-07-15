package ebk.data.entities.models.gdpr2;

import com.adjust.sdk.plugin.AdjustSociomantic;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b0 implements kotlinx.serialization.internal.b0 {
    public static final b0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        b0 b0Var = new b0();
        a = b0Var;
        b1 b1Var = new b1("ebk.data.entities.models.gdpr2.Gdpr2Purpose", b0Var, 6);
        b1Var.k("id", true);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, true);
        b1Var.k(AdjustSociomantic.SCMDescription, true);
        b1Var.k("descriptionLegal", true);
        b1Var.k("vendors", true);
        b1Var.k("illustrations", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = d0.g;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{kotlinx.serialization.internal.j0.a, o1Var, o1Var, o1Var, hVarArr[4].getValue(), hVarArr[5].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = d0.g;
        boolean z = true;
        int i = 0;
        int iK = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        List list = null;
        List list2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    iK = aVarB.k(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    strM = aVarB.m(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    strM2 = aVarB.m(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strM3 = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    list = (List) aVarB.D(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), list);
                    i |= 16;
                    break;
                case 5:
                    list2 = (List) aVarB.D(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list2);
                    i |= 32;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new d0(i, iK, strM, strM2, strM3, list, list2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        d0 d0Var = (d0) obj;
        d0Var.getClass();
        List list = d0Var.f;
        List list2 = d0Var.e;
        String str = d0Var.d;
        String str2 = d0Var.c;
        String str3 = d0Var.b;
        int i = d0Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = d0.g;
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(0, i, eVar);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 1, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 2, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 3, str);
        }
        boolean zQ = bVarB.q(eVar);
        kotlin.collections.g0 g0Var = kotlin.collections.g0.a;
        if (zQ || !kotlin.jvm.internal.n.d(list2, g0Var)) {
            bVarB.g(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), list2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, g0Var)) {
            bVarB.g(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
