package ebk.data.entities.models.location;

import androidx.transition.l0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import kotlin.collections.g0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements kotlinx.serialization.internal.b0 {
    public static final a a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.data.entities.models.location.EbkLocation", aVar, 7);
        b1Var.k("id", true);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, true);
        b1Var.k("optionalRegion", true);
        b1Var.k("latitude", true);
        b1Var.k("longitude", true);
        b1Var.k("radius", true);
        b1Var.k("subLocations", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = EbkLocation.h;
        kotlinx.serialization.internal.u uVar = kotlinx.serialization.internal.u.a;
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(uVar);
        kotlinx.serialization.b bVarD2 = io.ktor.utils.io.charsets.b.d(uVar);
        kotlinx.serialization.b bVarD3 = io.ktor.utils.io.charsets.b.d(uVar);
        kotlinx.serialization.b bVarD4 = io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[6].getValue());
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, bVarD, bVarD2, bVarD3, bVarD4};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = EbkLocation.h;
        Object obj = null;
        boolean z = true;
        int i = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        Double d = null;
        Double d2 = null;
        Double d3 = null;
        List list = null;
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
                    d = (Double) aVarB.A(eVar, 3, kotlinx.serialization.internal.u.a, d);
                    i |= 8;
                    break;
                case 4:
                    d2 = (Double) aVarB.A(eVar, 4, kotlinx.serialization.internal.u.a, d2);
                    i |= 16;
                    break;
                case 5:
                    d3 = (Double) aVarB.A(eVar, 5, kotlinx.serialization.internal.u.a, d3);
                    i |= 32;
                    break;
                case 6:
                    list = (List) aVarB.A(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), list);
                    i |= 64;
                    break;
                default:
                    l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new EbkLocation(i, strM, strM2, strM3, d, d2, d3, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        EbkLocation ebkLocation = (EbkLocation) obj;
        ebkLocation.getClass();
        List list = ebkLocation.g;
        Double d = ebkLocation.f;
        Double d2 = ebkLocation.e;
        Double d3 = ebkLocation.d;
        String str = ebkLocation.c;
        String str2 = ebkLocation.b;
        String str3 = ebkLocation.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = EbkLocation.h;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 0, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 1, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 2, str);
        }
        if (bVarB.q(eVar) || d3 != null) {
            bVarB.k(eVar, 3, kotlinx.serialization.internal.u.a, d3);
        }
        if (bVarB.q(eVar) || d2 != null) {
            bVarB.k(eVar, 4, kotlinx.serialization.internal.u.a, d2);
        }
        if (bVarB.q(eVar) || d != null) {
            bVarB.k(eVar, 5, kotlinx.serialization.internal.u.a, d);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, g0.a)) {
            bVarB.k(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
