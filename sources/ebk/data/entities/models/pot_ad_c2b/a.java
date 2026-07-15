package ebk.data.entities.models.pot_ad_c2b;

import androidx.transition.l0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b0 {
    public static final a a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.data.entities.models.pot_ad_c2b.Agency", aVar, 7);
        b1Var.k("activationDate", false);
        b1Var.k(AdjustSociomantic.SCMDescription, false);
        b1Var.k("followerCount", false);
        b1Var.k("id", false);
        b1Var.k("locationName", false);
        b1Var.k("logoUrl", false);
        b1Var.k("title", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(o1Var);
        kotlinx.serialization.b bVarD2 = io.ktor.utils.io.charsets.b.d(o1Var);
        j0 j0Var = j0.a;
        return new kotlinx.serialization.b[]{bVarD, bVarD2, io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        Integer num = null;
        Integer num2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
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
                    num = (Integer) aVarB.A(eVar, 2, j0.a, num);
                    i |= 4;
                    break;
                case 3:
                    num2 = (Integer) aVarB.A(eVar, 3, j0.a, num2);
                    i |= 8;
                    break;
                case 4:
                    str3 = (String) aVarB.A(eVar, 4, o1.a, str3);
                    i |= 16;
                    break;
                case 5:
                    str4 = (String) aVarB.A(eVar, 5, o1.a, str4);
                    i |= 32;
                    break;
                case 6:
                    str5 = (String) aVarB.A(eVar, 6, o1.a, str5);
                    i |= 64;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new c(i, str, str2, num, num2, str3, str4, str5);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        o1 o1Var = o1.a;
        bVarB.k(eVar, 0, o1Var, cVar.a);
        bVarB.k(eVar, 1, o1Var, cVar.b);
        j0 j0Var = j0.a;
        bVarB.k(eVar, 2, j0Var, cVar.c);
        bVarB.k(eVar, 3, j0Var, cVar.d);
        bVarB.k(eVar, 4, o1Var, cVar.e);
        bVarB.k(eVar, 5, o1Var, cVar.f);
        bVarB.k(eVar, 6, o1Var, cVar.g);
        bVarB.c(eVar);
    }
}
