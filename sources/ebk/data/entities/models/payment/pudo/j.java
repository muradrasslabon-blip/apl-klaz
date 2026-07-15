package ebk.data.entities.models.payment.pudo;

import androidx.transition.l0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import kotlin.collections.g0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements b0 {
    public static final j a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        j jVar = new j();
        a = jVar;
        b1 b1Var = new b1("ebk.data.entities.models.payment.pudo.PudoLocationResponse", jVar, 10);
        b1Var.k("id", false);
        b1Var.k("carrier", false);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, false);
        b1Var.k("type", false);
        b1Var.k("address", false);
        b1Var.k("coordinates", false);
        b1Var.k("distance", false);
        b1Var.k("services", true);
        b1Var.k("openingHours", true);
        b1Var.k("closurePeriods", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = l.k;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var, a.a, g.a, kotlinx.serialization.internal.u.a, hVarArr[7].getValue(), io.ktor.utils.io.charsets.b.d(t.a), hVarArr[9].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = l.k;
        double dC = 0.0d;
        List list = null;
        boolean z = true;
        List list2 = null;
        v vVar = null;
        int i = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        c cVar2 = null;
        i iVar = null;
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
                    strM4 = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    cVar2 = (c) aVarB.D(eVar, 4, a.a, cVar2);
                    i |= 16;
                    break;
                case 5:
                    iVar = (i) aVarB.D(eVar, 5, g.a, iVar);
                    i |= 32;
                    break;
                case 6:
                    dC = aVarB.C(eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    list2 = (List) aVarB.D(eVar, 7, (kotlinx.serialization.b) hVarArr[7].getValue(), list2);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    vVar = (v) aVarB.A(eVar, 8, t.a, vVar);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                case 9:
                    list = (List) aVarB.D(eVar, 9, (kotlinx.serialization.b) hVarArr[9].getValue(), list);
                    i |= 512;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new l(i, strM, strM2, strM3, strM4, cVar2, iVar, dC, list2, vVar, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        l lVar = (l) obj;
        lVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = l.k;
        String str = lVar.a;
        List list = lVar.j;
        v vVar = lVar.i;
        List list2 = lVar.h;
        bVarB.B(eVar, 0, str);
        bVarB.B(eVar, 1, lVar.b);
        bVarB.B(eVar, 2, lVar.c);
        bVarB.B(eVar, 3, lVar.d);
        bVarB.g(eVar, 4, a.a, lVar.e);
        bVarB.g(eVar, 5, g.a, lVar.f);
        bVarB.D(eVar, 6, lVar.g);
        boolean zQ = bVarB.q(eVar);
        g0 g0Var = g0.a;
        if (zQ || !kotlin.jvm.internal.n.d(list2, g0Var)) {
            bVarB.g(eVar, 7, (kotlinx.serialization.b) hVarArr[7].getValue(), list2);
        }
        if (bVarB.q(eVar) || vVar != null) {
            bVarB.k(eVar, 8, t.a, vVar);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, g0Var)) {
            bVarB.g(eVar, 9, (kotlinx.serialization.b) hVarArr[9].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
