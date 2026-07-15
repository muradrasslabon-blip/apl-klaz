package ebk.data.repository.post_ad;

import androidx.transition.l0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements b0 {
    public static final b a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        b bVar = new b();
        a = bVar;
        b1 b1Var = new b1("ebk.data.repository.post_ad.PostAdAIGenerationError", bVar, 6);
        b1Var.k("type", true);
        b1Var.k("title", true);
        b1Var.k("status", true);
        b1Var.k("detail", true);
        b1Var.k("instance", true);
        b1Var.k("localizedMessage", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(j0.a), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        Integer num = null;
        String str = null;
        String str2 = null;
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
                    str3 = (String) aVarB.A(eVar, 3, o1.a, str3);
                    i |= 8;
                    break;
                case 4:
                    str4 = (String) aVarB.A(eVar, 4, o1.a, str4);
                    i |= 16;
                    break;
                case 5:
                    str5 = (String) aVarB.A(eVar, 5, o1.a, str5);
                    i |= 32;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new d(i, num, str, str2, str3, str4, str5);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        d dVar2 = (d) obj;
        dVar2.getClass();
        String str = dVar2.f;
        String str2 = dVar2.e;
        String str3 = dVar2.d;
        Integer num = dVar2.c;
        String str4 = dVar2.b;
        String str5 = dVar2.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || str5 != null) {
            bVarB.k(eVar, 0, o1.a, str5);
        }
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 1, o1.a, str4);
        }
        if (bVarB.q(eVar) || num != null) {
            bVarB.k(eVar, 2, j0.a, num);
        }
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 3, o1.a, str3);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 4, o1.a, str2);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 5, o1.a, str);
        }
        bVarB.c(eVar);
    }
}
