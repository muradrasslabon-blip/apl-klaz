package ebk.data.entities.models.ad;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g1 implements kotlinx.serialization.internal.b0 {
    public static final g1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        g1 g1Var = new g1();
        a = g1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.AttributeJson", g1Var, 9);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, true);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.VALUE, true);
        b1Var.k("range-value", true);
        b1Var.k("localized-label", true);
        b1Var.k("unit", true);
        b1Var.k("type", true);
        b1Var.k("search-display", true);
        b1Var.k("group-name", true);
        b1Var.k("group-localized-label", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = i1.j;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, hVarArr[1].getValue(), io.ktor.utils.io.charsets.b.d(c8.a), o1Var, o1Var, o1Var, o1Var, o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = i1.j;
        Object obj = null;
        boolean z = true;
        int i = 0;
        String strM = null;
        List list = null;
        e8 e8Var = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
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
                    list = (List) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
                    i |= 2;
                    break;
                case 2:
                    e8Var = (e8) aVarB.A(eVar, 2, c8.a, e8Var);
                    i |= 4;
                    break;
                case 3:
                    strM2 = aVarB.m(eVar, 3);
                    i |= 8;
                    continue;
                case 4:
                    strM3 = aVarB.m(eVar, 4);
                    i |= 16;
                    continue;
                case 5:
                    strM4 = aVarB.m(eVar, 5);
                    i |= 32;
                    continue;
                case 6:
                    strM5 = aVarB.m(eVar, 6);
                    i |= 64;
                    continue;
                case 7:
                    strM6 = aVarB.m(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    continue;
                case 8:
                    strM7 = aVarB.m(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    continue;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new i1(i, strM, list, e8Var, strM2, strM3, strM4, strM5, strM6, strM7);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        i1 i1Var = (i1) obj;
        i1Var.getClass();
        String str = i1Var.i;
        String str2 = i1Var.h;
        String str3 = i1Var.g;
        String str4 = i1Var.f;
        String str5 = i1Var.e;
        String str6 = i1Var.d;
        e8 e8Var = i1Var.c;
        List list = i1Var.b;
        String str7 = i1Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = i1.j;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str7, "")) {
            bVarB.B(eVar, 0, str7);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
        }
        if (bVarB.q(eVar) || e8Var != null) {
            bVarB.k(eVar, 2, c8.a, e8Var);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str6, "")) {
            bVarB.B(eVar, 3, str6);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str5, "")) {
            bVarB.B(eVar, 4, str5);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str4, "")) {
            bVarB.B(eVar, 5, str4);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 6, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 7, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 8, str);
        }
        bVarB.c(eVar);
    }
}
