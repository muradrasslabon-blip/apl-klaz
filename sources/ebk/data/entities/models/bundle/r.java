package ebk.data.entities.models.bundle;

import com.adjust.sdk.plugin.AdjustSociomantic;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r implements kotlinx.serialization.internal.b0 {
    public static final r a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        r rVar = new r();
        a = rVar;
        b1 b1Var = new b1("ebk.data.entities.models.bundle.Bundle", rVar, 8);
        b1Var.k("id", true);
        b1Var.k("title", true);
        b1Var.k(AdjustSociomantic.SCMDescription, true);
        b1Var.k("hint", true);
        b1Var.k("isRecommended", true);
        b1Var.k("isDefault", true);
        b1Var.k("options", true);
        b1Var.k("features", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(o1Var);
        kotlinx.serialization.b bVarD2 = io.ktor.utils.io.charsets.b.d(g0.a);
        kotlinx.serialization.b bVarD3 = io.ktor.utils.io.charsets.b.d(w.a);
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, bVarD, gVar, gVar, bVarD2, bVarD3};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        boolean zX = false;
        boolean zX2 = false;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String str = null;
        i0 i0Var = null;
        y yVar = null;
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
                    str = (String) aVarB.A(eVar, 3, o1.a, str);
                    i |= 8;
                    break;
                case 4:
                    zX = aVarB.x(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    zX2 = aVarB.x(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    i0Var = (i0) aVarB.A(eVar, 6, g0.a, i0Var);
                    i |= 64;
                    break;
                case 7:
                    yVar = (y) aVarB.A(eVar, 7, w.a, yVar);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new t(i, strM, strM2, strM3, str, zX, zX2, i0Var, yVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        t tVar = (t) obj;
        tVar.getClass();
        y yVar = tVar.h;
        i0 i0Var = tVar.g;
        boolean z = tVar.f;
        boolean z2 = tVar.e;
        String str = tVar.d;
        String str2 = tVar.c;
        String str3 = tVar.b;
        String str4 = tVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str4, "")) {
            bVarB.B(eVar, 0, str4);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 1, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 2, str2);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 3, o1.a, str);
        }
        if (bVarB.q(eVar) || z2) {
            bVarB.z(eVar, 4, z2);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 5, z);
        }
        if (bVarB.q(eVar) || i0Var != null) {
            bVarB.k(eVar, 6, g0.a, i0Var);
        }
        if (bVarB.q(eVar) || yVar != null) {
            bVarB.k(eVar, 7, w.a, yVar);
        }
        bVarB.c(eVar);
    }
}
