package ebk.data.entities.models.abtest;

import androidx.transition.l0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import java.util.Map;
import kotlin.collections.h0;
import kotlin.jvm.internal.n;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements b0 {
    public static final c a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        c cVar = new c();
        a = cVar;
        b1 b1Var = new b1("ebk.data.entities.models.abtest.ABTestGroup", cVar, 8);
        b1Var.k("testName", false);
        b1Var.k("testGroup", false);
        b1Var.k("testDescription", false);
        b1Var.k("testTags", false);
        b1Var.k("allTestGroups", false);
        b1Var.k("framework", true);
        b1Var.k("variables", true);
        b1Var.k("isEnvironmentEnabled", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = h.i;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, hVarArr[3].getValue(), hVarArr[4].getValue(), hVarArr[5].getValue(), hVarArr[6].getValue(), kotlinx.serialization.internal.g.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = h.i;
        Object obj = null;
        boolean z = true;
        int i = 0;
        boolean zX = false;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        List list = null;
        List list2 = null;
        b bVar = null;
        Map map = null;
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
                    list = (List) aVarB.D(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), list);
                    i |= 8;
                    break;
                case 4:
                    list2 = (List) aVarB.D(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), list2);
                    i |= 16;
                    break;
                case 5:
                    bVar = (b) aVarB.D(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), bVar);
                    i |= 32;
                    break;
                case 6:
                    map = (Map) aVarB.D(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), map);
                    i |= 64;
                    break;
                case 7:
                    zX = aVarB.x(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    continue;
                default:
                    l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new h(i, strM, strM2, strM3, list, list2, bVar, map, zX);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        h hVar = (h) obj;
        hVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = h.i;
        String str = hVar.a;
        boolean z = hVar.h;
        Map map = hVar.g;
        b bVar = hVar.f;
        bVarB.B(eVar, 0, str);
        bVarB.B(eVar, 1, hVar.b);
        bVarB.B(eVar, 2, hVar.c);
        bVarB.g(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), hVar.d);
        bVarB.g(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), hVar.e);
        if (bVarB.q(eVar) || bVar != b.UNSUPPORTED) {
            bVarB.g(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), bVar);
        }
        if (bVarB.q(eVar) || !n.d(map, h0.a)) {
            bVarB.g(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), map);
        }
        if (bVarB.q(eVar) || !z) {
            bVarB.z(eVar, 7, z);
        }
        bVarB.c(eVar);
    }
}
