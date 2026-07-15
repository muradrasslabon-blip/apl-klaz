package ebk.data.entities.models.location;

import androidx.transition.l0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements kotlinx.serialization.internal.b0 {
    public static final l a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        l lVar = new l();
        a = lVar;
        b1 b1Var = new b1("ebk.data.entities.models.location.LocationTree", lVar, 10);
        b1Var.k("l1LocationId", true);
        b1Var.k("l1LocationName", true);
        b1Var.k("l2LocationId", true);
        b1Var.k("l2LocationName", true);
        b1Var.k("l3LocationId", true);
        b1Var.k("l3LocationName", true);
        b1Var.k("l4LocationId", true);
        b1Var.k("l4LocationName", true);
        b1Var.k("selectedLocationId", true);
        b1Var.k("selectedLocationName", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        String strM8 = null;
        String strM9 = null;
        String strM10 = null;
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
                    strM5 = aVarB.m(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    strM6 = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    strM7 = aVarB.m(eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    strM8 = aVarB.m(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    strM9 = aVarB.m(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                case 9:
                    strM10 = aVarB.m(eVar, 9);
                    i |= 512;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new n(i, strM, strM2, strM3, strM4, strM5, strM6, strM7, strM8, strM9, strM10);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        n nVar = (n) obj;
        nVar.getClass();
        String str = nVar.j;
        String str2 = nVar.i;
        String str3 = nVar.h;
        String str4 = nVar.g;
        String str5 = nVar.f;
        String str6 = nVar.e;
        String str7 = nVar.d;
        String str8 = nVar.c;
        String str9 = nVar.b;
        String str10 = nVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str10, "")) {
            bVarB.B(eVar, 0, str10);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str9, "")) {
            bVarB.B(eVar, 1, str9);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str8, "")) {
            bVarB.B(eVar, 2, str8);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str7, "")) {
            bVarB.B(eVar, 3, str7);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str6, "")) {
            bVarB.B(eVar, 4, str6);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str5, "")) {
            bVarB.B(eVar, 5, str5);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str4, "")) {
            bVarB.B(eVar, 6, str4);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 7, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 8, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 9, str);
        }
        bVarB.c(eVar);
    }
}
