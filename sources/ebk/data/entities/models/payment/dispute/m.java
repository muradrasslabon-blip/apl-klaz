package ebk.data.entities.models.payment.dispute;

import com.adjust.sdk.plugin.AdjustSociomantic;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements kotlinx.serialization.internal.b0 {
    public static final m a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        m mVar = new m();
        a = mVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.dispute.CreateDisputeRequestBody", mVar, 7);
        b1Var.k("transactionId", false);
        b1Var.k("type", false);
        b1Var.k("subType", false);
        b1Var.k(AdjustSociomantic.SCMDescription, false);
        b1Var.k("sourcePlatform", true);
        b1Var.k("media", true);
        b1Var.k("asp", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) o.h[5].getValue());
        kotlinx.serialization.b bVarD2 = io.ktor.utils.io.charsets.b.d(a.a);
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var, o1Var, bVarD, bVarD2};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = o.h;
        Object obj = null;
        boolean z = true;
        int i = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        List list = null;
        c cVar2 = null;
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
                    list = (List) aVarB.A(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list);
                    i |= 32;
                    break;
                case 6:
                    cVar2 = (c) aVarB.A(eVar, 6, a.a, cVar2);
                    i |= 64;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new o(i, strM, strM2, strM3, strM4, strM5, list, cVar2);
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
        kotlin.h[] hVarArr = o.h;
        String str = oVar.a;
        c cVar = oVar.g;
        List list = oVar.f;
        String str2 = oVar.e;
        bVarB.B(eVar, 0, str);
        bVarB.B(eVar, 1, oVar.b);
        bVarB.B(eVar, 2, oVar.c);
        bVarB.B(eVar, 3, oVar.d);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "ANDROID")) {
            bVarB.B(eVar, 4, str2);
        }
        if (bVarB.q(eVar) || list != null) {
            bVarB.k(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list);
        }
        if (bVarB.q(eVar) || cVar != null) {
            bVarB.k(eVar, 6, a.a, cVar);
        }
        bVarB.c(eVar);
    }
}
