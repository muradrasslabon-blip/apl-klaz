package ebk.data.entities.models.gdpr2;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements kotlinx.serialization.internal.b0 {
    public static final d a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        d dVar = new d();
        a = dVar;
        b1 b1Var = new b1("ebk.data.entities.models.gdpr2.Gdpr2ConsentDecoded", dVar, 11);
        b1Var.k("purposes", true);
        b1Var.k("legIntPurposes", true);
        b1Var.k("customPurposes", true);
        b1Var.k("specialFeatures", true);
        b1Var.k("vendors", true);
        b1Var.k("legIntVendors", true);
        b1Var.k("customVendors", true);
        b1Var.k("ekConsentBucket", true);
        b1Var.k("googleConsentGiven", true);
        b1Var.k("inAppData", true);
        b1Var.k("disclosedVendors", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = f.l;
        return new kotlinx.serialization.b[]{hVarArr[0].getValue(), hVarArr[1].getValue(), hVarArr[2].getValue(), hVarArr[3].getValue(), hVarArr[4].getValue(), hVarArr[5].getValue(), hVarArr[6].getValue(), o1.a, kotlinx.serialization.internal.g.a, hVarArr[9].getValue(), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[10].getValue())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = f.l;
        List list = null;
        boolean z = true;
        Map map = null;
        int i = 0;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        List list6 = null;
        List list7 = null;
        List list8 = null;
        String strM = null;
        boolean zX = false;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    list2 = (List) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list2);
                    i |= 1;
                    break;
                case 1:
                    list3 = (List) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list3);
                    i |= 2;
                    break;
                case 2:
                    list4 = (List) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list4);
                    i |= 4;
                    break;
                case 3:
                    list5 = (List) aVarB.D(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), list5);
                    i |= 8;
                    break;
                case 4:
                    list6 = (List) aVarB.D(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), list6);
                    i |= 16;
                    break;
                case 5:
                    list7 = (List) aVarB.D(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list7);
                    i |= 32;
                    break;
                case 6:
                    list8 = (List) aVarB.D(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), list8);
                    i |= 64;
                    break;
                case 7:
                    strM = aVarB.m(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    zX = aVarB.x(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                case 9:
                    map = (Map) aVarB.D(eVar, 9, (kotlinx.serialization.b) hVarArr[9].getValue(), map);
                    i |= 512;
                    break;
                case 10:
                    list = (List) aVarB.A(eVar, 10, (kotlinx.serialization.b) hVarArr[10].getValue(), list);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new f(i, list2, list3, list4, list5, list6, list7, list8, strM, zX, map, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        kotlin.h[] hVarArr;
        f fVar = (f) obj;
        fVar.getClass();
        List list = fVar.k;
        Map map = fVar.j;
        boolean z = fVar.i;
        String str = fVar.h;
        List list2 = fVar.g;
        List list3 = fVar.f;
        List list4 = fVar.e;
        List list5 = fVar.d;
        List list6 = fVar.c;
        List list7 = fVar.b;
        List list8 = fVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr2 = f.l;
        boolean zQ = bVarB.q(eVar);
        kotlin.collections.g0 g0Var = kotlin.collections.g0.a;
        if (!zQ && kotlin.jvm.internal.n.d(list8, g0Var)) {
            hVarArr = hVarArr2;
        } else {
            hVarArr = hVarArr2;
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr2[0].getValue(), list8);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list7, g0Var)) {
            bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list7);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list6, g0Var)) {
            bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list6);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list5, g0Var)) {
            bVarB.g(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), list5);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list4, g0Var)) {
            bVarB.g(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), list4);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list3, g0Var)) {
            bVarB.g(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list2, g0Var)) {
            bVarB.g(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), list2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 7, str);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 8, z);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(map, kotlin.collections.h0.a)) {
            bVarB.g(eVar, 9, (kotlinx.serialization.b) hVarArr[9].getValue(), map);
        }
        if (bVarB.q(eVar) || list != null) {
            bVarB.k(eVar, 10, (kotlinx.serialization.b) hVarArr[10].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
