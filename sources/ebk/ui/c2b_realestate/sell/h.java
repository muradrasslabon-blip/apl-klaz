package ebk.ui.c2b_realestate.sell;

import androidx.transition.l0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements b0 {
    public static final h a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        h hVar = new h();
        a = hVar;
        b1 b1Var = new b1("ebk.ui.c2b_realestate.sell.RealEstateC2bTracker.C2bUserTrackingDetails", hVar, 8);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, true);
        b1Var.k("surname", true);
        b1Var.k("comment", true);
        b1Var.k("location", true);
        b1Var.k("street", true);
        b1Var.k("phoneNumber", true);
        b1Var.k("zipCode", true);
        b1Var.k("surveyOptIn", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        j0 j0Var = j0.a;
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(j0Var);
        kotlinx.serialization.b bVarD2 = io.ktor.utils.io.charsets.b.d(j0Var);
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{bVarD, bVarD2, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(o1Var), kotlinx.serialization.internal.g.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        boolean zX = false;
        Integer num = null;
        Integer num2 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        Integer num3 = null;
        String str4 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    num = (Integer) aVarB.A(eVar, 0, j0.a, num);
                    i |= 1;
                    break;
                case 1:
                    num2 = (Integer) aVarB.A(eVar, 1, j0.a, num2);
                    i |= 2;
                    break;
                case 2:
                    str = (String) aVarB.A(eVar, 2, o1.a, str);
                    i |= 4;
                    break;
                case 3:
                    str2 = (String) aVarB.A(eVar, 3, o1.a, str2);
                    i |= 8;
                    break;
                case 4:
                    str3 = (String) aVarB.A(eVar, 4, o1.a, str3);
                    i |= 16;
                    break;
                case 5:
                    num3 = (Integer) aVarB.A(eVar, 5, j0.a, num3);
                    i |= 32;
                    break;
                case 6:
                    str4 = (String) aVarB.A(eVar, 6, o1.a, str4);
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
        return new j(i, num, num2, str, str2, str3, num3, str4, zX);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        j jVar = (j) obj;
        jVar.getClass();
        boolean z = jVar.h;
        String str = jVar.g;
        Integer num = jVar.f;
        String str2 = jVar.e;
        String str3 = jVar.d;
        String str4 = jVar.c;
        Integer num2 = jVar.b;
        Integer num3 = jVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || num3 != null) {
            bVarB.k(eVar, 0, j0.a, num3);
        }
        if (bVarB.q(eVar) || num2 != null) {
            bVarB.k(eVar, 1, j0.a, num2);
        }
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 2, o1.a, str4);
        }
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 3, o1.a, str3);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 4, o1.a, str2);
        }
        if (bVarB.q(eVar) || num != null) {
            bVarB.k(eVar, 5, j0.a, num);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 6, o1.a, str);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 7, z);
        }
        bVarB.c(eVar);
    }
}
