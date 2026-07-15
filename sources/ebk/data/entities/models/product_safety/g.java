package ebk.data.entities.models.product_safety;

import androidx.transition.l0;
import com.google.android.gms.common.Scopes;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements b0 {
    public static final g a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        g gVar = new g();
        a = gVar;
        b1 b1Var = new b1("ebk.data.entities.models.product_safety.ManufacturerRequest", gVar, 7);
        b1Var.k("companyName", false);
        b1Var.k("postalAddress", false);
        b1Var.k(Scopes.EMAIL, false);
        b1Var.k("isInsideEu", false);
        b1Var.k("euContactName", true);
        b1Var.k("euContactPostalAddress", true);
        b1Var.k("euContactEmail", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, kotlinx.serialization.internal.g.a, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        boolean zX = false;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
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
                    zX = aVarB.x(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    str = (String) aVarB.A(eVar, 4, o1.a, str);
                    i |= 16;
                    break;
                case 5:
                    str2 = (String) aVarB.A(eVar, 5, o1.a, str2);
                    i |= 32;
                    break;
                case 6:
                    str3 = (String) aVarB.A(eVar, 6, o1.a, str3);
                    i |= 64;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new i(i, strM, strM2, strM3, str, str2, str3, zX);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        String str = iVar.a;
        String str2 = iVar.g;
        String str3 = iVar.f;
        String str4 = iVar.e;
        bVarB.B(eVar, 0, str);
        bVarB.B(eVar, 1, iVar.b);
        bVarB.B(eVar, 2, iVar.c);
        bVarB.z(eVar, 3, iVar.d);
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 4, o1.a, str4);
        }
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 5, o1.a, str3);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 6, o1.a, str2);
        }
        bVarB.c(eVar);
    }
}
