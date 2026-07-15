package ebk.data.entities.models.ad.pro_quota;

import androidx.transition.l0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import java.util.Map;
import kotlin.collections.h0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w implements kotlinx.serialization.internal.b0 {
    public static final w a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        w wVar = new w();
        a = wVar;
        b1 b1Var = new b1("ebk.data.entities.models.ad.pro_quota.QuotaValidationResponse", wVar, 6);
        b1Var.k("title", true);
        b1Var.k(AdjustSociomantic.SCMDescription, true);
        b1Var.k("primaryActionType", true);
        b1Var.k("secondaryActionType", true);
        b1Var.k("reasonCode", true);
        b1Var.k("placeholders", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = y.g;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[2].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[3].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[4].getValue()), hVarArr[5].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = y.g;
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        q qVar = null;
        q qVar2 = null;
        v vVar = null;
        Map map = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) aVarB.A(eVar, 0, o1.a, str);
                    i |= 1;
                    break;
                case 1:
                    str2 = (String) aVarB.A(eVar, 1, o1.a, str2);
                    i |= 2;
                    break;
                case 2:
                    qVar = (q) aVarB.A(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), qVar);
                    i |= 4;
                    break;
                case 3:
                    qVar2 = (q) aVarB.A(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), qVar2);
                    i |= 8;
                    break;
                case 4:
                    vVar = (v) aVarB.A(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), vVar);
                    i |= 16;
                    break;
                case 5:
                    map = (Map) aVarB.D(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), map);
                    i |= 32;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new y(i, str, str2, qVar, qVar2, vVar, map);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        y yVar = (y) obj;
        yVar.getClass();
        Map map = yVar.f;
        v vVar = yVar.e;
        q qVar = yVar.d;
        q qVar2 = yVar.c;
        String str = yVar.b;
        String str2 = yVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = y.g;
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 0, o1.a, str2);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 1, o1.a, str);
        }
        if (bVarB.q(eVar) || qVar2 != null) {
            bVarB.k(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), qVar2);
        }
        if (bVarB.q(eVar) || qVar != null) {
            bVarB.k(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), qVar);
        }
        if (bVarB.q(eVar) || vVar != null) {
            bVarB.k(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), vVar);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(map, h0.a)) {
            bVarB.g(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), map);
        }
        bVarB.c(eVar);
    }
}
