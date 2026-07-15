package ebk.data.entities.models.contact;

import androidx.transition.l0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class y implements kotlinx.serialization.internal.b0 {
    public static final y a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        y yVar = new y();
        a = yVar;
        b1 b1Var = new b1("ebk.data.entities.models.contact.LegalDisclaimerExtensionResponse", yVar, 3);
        b1Var.k("text", true);
        b1Var.k("expandText", true);
        b1Var.k("collapseText", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                str = (String) aVarB.A(eVar, 0, o1.a, str);
                i |= 1;
            } else if (iN == 1) {
                str2 = (String) aVarB.A(eVar, 1, o1.a, str2);
                i |= 2;
            } else {
                if (iN != 2) {
                    l0.e(iN);
                    return null;
                }
                str3 = (String) aVarB.A(eVar, 2, o1.a, str3);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new a0(i, str, str2, str3);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        a0 a0Var = (a0) obj;
        a0Var.getClass();
        String str = a0Var.c;
        String str2 = a0Var.b;
        String str3 = a0Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.k(eVar, 0, o1.a, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.k(eVar, 1, o1.a, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.k(eVar, 2, o1.a, str);
        }
        bVarB.c(eVar);
    }
}
