package ebk.data.entities.models.pot_ad_c2b;

import androidx.transition.l0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements b0 {
    public static final h a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        h hVar = new h();
        a = hVar;
        b1 b1Var = new b1("ebk.data.entities.models.pot_ad_c2b.C2bUserDetails", hVar, 11);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, true);
        b1Var.k("surname", true);
        b1Var.k("comment", true);
        b1Var.k("location", true);
        b1Var.k("openAddress", true);
        b1Var.k("phoneNumber", true);
        b1Var.k("zipCode", true);
        b1Var.k("availability", true);
        b1Var.k("surveyOptIn", true);
        b1Var.k("referenceId", true);
        b1Var.k("leadGenerationType", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = j.l;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[7].getValue()), kotlinx.serialization.internal.g.a, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[10].getValue())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlin.h[] hVarArr;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr2 = j.l;
        l lVar = null;
        String str = null;
        boolean z = true;
        d dVar = null;
        int i = 0;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        boolean zX = false;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    hVarArr = hVarArr2;
                    str2 = (String) aVarB.A(eVar, 0, o1.a, str2);
                    i |= 1;
                    break;
                case 1:
                    hVarArr = hVarArr2;
                    str3 = (String) aVarB.A(eVar, 1, o1.a, str3);
                    i |= 2;
                    break;
                case 2:
                    hVarArr = hVarArr2;
                    str4 = (String) aVarB.A(eVar, 2, o1.a, str4);
                    i |= 4;
                    break;
                case 3:
                    hVarArr = hVarArr2;
                    str5 = (String) aVarB.A(eVar, 3, o1.a, str5);
                    i |= 8;
                    break;
                case 4:
                    hVarArr = hVarArr2;
                    str6 = (String) aVarB.A(eVar, 4, o1.a, str6);
                    i |= 16;
                    break;
                case 5:
                    hVarArr = hVarArr2;
                    str7 = (String) aVarB.A(eVar, 5, o1.a, str7);
                    i |= 32;
                    break;
                case 6:
                    hVarArr = hVarArr2;
                    str8 = (String) aVarB.A(eVar, 6, o1.a, str8);
                    i |= 64;
                    break;
                case 7:
                    hVarArr = hVarArr2;
                    dVar = (d) aVarB.A(eVar, 7, (kotlinx.serialization.b) hVarArr[7].getValue(), dVar);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    hVarArr = hVarArr2;
                    zX = aVarB.x(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                case 9:
                    hVarArr = hVarArr2;
                    str = (String) aVarB.A(eVar, 9, o1.a, str);
                    i |= 512;
                    break;
                case 10:
                    hVarArr = hVarArr2;
                    lVar = (l) aVarB.A(eVar, 10, (kotlinx.serialization.b) hVarArr2[10].getValue(), lVar);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
            hVarArr2 = hVarArr;
        }
        aVarB.c(eVar);
        return new j(i, str2, str3, str4, str5, str6, str7, str8, dVar, zX, str, lVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        j jVar = (j) obj;
        jVar.getClass();
        l lVar = jVar.k;
        String str = jVar.j;
        boolean z = jVar.i;
        d dVar2 = jVar.h;
        String str2 = jVar.g;
        String str3 = jVar.f;
        String str4 = jVar.e;
        String str5 = jVar.d;
        String str6 = jVar.c;
        String str7 = jVar.b;
        String str8 = jVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = j.l;
        if (bVarB.q(eVar) || str8 != null) {
            bVarB.k(eVar, 0, o1.a, str8);
        }
        if (bVarB.q(eVar) || str7 != null) {
            bVarB.k(eVar, 1, o1.a, str7);
        }
        if (bVarB.q(eVar) || str6 != null) {
            bVarB.k(eVar, 2, o1.a, str6);
        }
        if (bVarB.q(eVar) || str5 != null) {
            bVarB.k(eVar, 3, o1.a, str5);
        }
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 4, o1.a, str4);
        }
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 5, o1.a, str3);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 6, o1.a, str2);
        }
        if (bVarB.q(eVar) || dVar2 != null) {
            bVarB.k(eVar, 7, (kotlinx.serialization.b) hVarArr[7].getValue(), dVar2);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 8, z);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 9, o1.a, str);
        }
        if (bVarB.q(eVar) || lVar != null) {
            bVarB.k(eVar, 10, (kotlinx.serialization.b) hVarArr[10].getValue(), lVar);
        }
        bVarB.c(eVar);
    }
}
