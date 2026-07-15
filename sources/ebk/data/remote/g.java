package ebk.data.remote;

import androidx.transition.l0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements b0 {
    public static final g a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        g gVar = new g();
        a = gVar;
        b1 b1Var = new b1("ebk.data.remote.ClientNotSupportedError", gVar, 6);
        b1Var.k("status", true);
        b1Var.k("title", true);
        b1Var.k("type", true);
        b1Var.k("detail", true);
        b1Var.k("localizedTitle", true);
        b1Var.k("localizedMessage", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{j0.a, o1Var, o1Var, o1Var, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        int iK = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String str = null;
        String str2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    iK = aVarB.k(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    strM = aVarB.m(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    strM2 = aVarB.m(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strM3 = aVarB.m(eVar, 3);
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
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new i(i, iK, strM, strM2, strM3, str, str2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        String str = iVar.f;
        String str2 = iVar.e;
        String str3 = iVar.d;
        String str4 = iVar.c;
        String str5 = iVar.b;
        int i = iVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(0, i, eVar);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str5, "")) {
            bVarB.B(eVar, 1, str5);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str4, "")) {
            bVarB.B(eVar, 2, str4);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 3, str3);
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
