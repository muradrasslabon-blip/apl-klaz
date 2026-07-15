package ebk.data.entities.models.feature;

import androidx.transition.l0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o implements b0 {
    public static final o a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        o oVar = new o();
        a = oVar;
        b1 b1Var = new b1("ebk.data.entities.models.feature.ContinuousFeatureAd", oVar, 7);
        b1Var.k("id", true);
        b1Var.k("title", true);
        b1Var.k(AdjustSociomantic.SCMSalePrice, true);
        b1Var.k("activationDate", true);
        b1Var.k("adImage", true);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, true);
        b1Var.k("usageType", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) q.h[6].getValue());
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var, o1Var, kotlinx.serialization.internal.g.a, bVarD};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = q.h;
        Object obj = null;
        boolean z = true;
        int i = 0;
        boolean zX = false;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        k kVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    continue;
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
                    zX = aVarB.x(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    kVar = (k) aVarB.A(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), kVar);
                    i |= 64;
                    break;
                default:
                    l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new q(i, strM, strM2, strM3, strM4, strM5, zX, kVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        q qVar = (q) obj;
        qVar.getClass();
        k kVar = qVar.g;
        boolean z = qVar.f;
        String str = qVar.e;
        String str2 = qVar.d;
        String str3 = qVar.c;
        String str4 = qVar.b;
        String str5 = qVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = q.h;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str5, "")) {
            bVarB.B(eVar, 0, str5);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str4, "")) {
            bVarB.B(eVar, 1, str4);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 2, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 3, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 4, str);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 5, z);
        }
        if (bVarB.q(eVar) || kVar != null) {
            bVarB.k(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), kVar);
        }
        bVarB.c(eVar);
    }
}
