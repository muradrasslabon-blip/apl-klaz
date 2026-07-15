package de.kleinanzeigen.liberty.platinum.model;

import androidx.transition.l0;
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
        b1 b1Var = new b1("de.kleinanzeigen.liberty.platinum.model.RequestInfo", rVar, 6);
        b1Var.k("pageType", false);
        b1Var.k("browserAgent", false);
        b1Var.k("sessionId", false);
        b1Var.k("pageStyle", true);
        b1Var.k("isBackfill", true);
        b1Var.k("uasEnabled", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(o1Var);
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, bVarD, io.ktor.utils.io.charsets.b.d(gVar), io.ktor.utils.io.charsets.b.d(gVar)};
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
        String str = null;
        Boolean bool = null;
        Boolean bool2 = null;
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
                    str = (String) aVarB.A(eVar, 3, o1.a, str);
                    i |= 8;
                    break;
                case 4:
                    bool = (Boolean) aVarB.A(eVar, 4, kotlinx.serialization.internal.g.a, bool);
                    i |= 16;
                    break;
                case 5:
                    bool2 = (Boolean) aVarB.A(eVar, 5, kotlinx.serialization.internal.g.a, bool2);
                    i |= 32;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new t(i, strM, strM2, strM3, str, bool, bool2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        t tVar = (t) obj;
        tVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        String str = tVar.a;
        Boolean bool = tVar.f;
        Boolean bool2 = tVar.e;
        String str2 = tVar.d;
        bVarB.B(eVar, 0, str);
        bVarB.B(eVar, 1, tVar.b);
        bVarB.B(eVar, 2, tVar.c);
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 3, o1.a, str2);
        }
        if (bVarB.q(eVar) || bool2 != null) {
            bVarB.k(eVar, 4, kotlinx.serialization.internal.g.a, bool2);
        }
        if (bVarB.q(eVar) || bool != null) {
            bVarB.k(eVar, 5, kotlinx.serialization.internal.g.a, bool);
        }
        bVarB.c(eVar);
    }
}
