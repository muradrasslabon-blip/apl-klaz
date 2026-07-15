package ebk.data.entities.responses.postAdSuggestion;

import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g0 implements kotlinx.serialization.internal.b0 {
    public static final g0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        g0 g0Var = new g0();
        a = g0Var;
        b1 b1Var = new b1("ebk.data.entities.responses.postAdSuggestion.PostAdSuggestionResponseData", g0Var, 5);
        b1Var.k("priceSuggestionResponse", true);
        b1Var.k("attributeSuggestionResponse", true);
        b1Var.k("categorySuggestionResponse", true);
        b1Var.k("imprintSuggestionResponse", true);
        b1Var.k("packageSizeSuggestionResponse", true);
        b1Var.l(new ebk.data.entities.models.ad.g(1, new String[]{"packageSizeSuggestionResponse", "packageSizeSuggestion"}));
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(j0.a), io.ktor.utils.io.charsets.b.d(a.a), io.ktor.utils.io.charsets.b.d(j.a), io.ktor.utils.io.charsets.b.d(r.a), io.ktor.utils.io.charsets.b.d(u.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        l0 l0Var = null;
        c cVar2 = null;
        l lVar = null;
        t tVar = null;
        w wVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                l0Var = (l0) aVarB.A(eVar, 0, j0.a, l0Var);
                i |= 1;
            } else if (iN == 1) {
                cVar2 = (c) aVarB.A(eVar, 1, a.a, cVar2);
                i |= 2;
            } else if (iN == 2) {
                lVar = (l) aVarB.A(eVar, 2, j.a, lVar);
                i |= 4;
            } else if (iN == 3) {
                tVar = (t) aVarB.A(eVar, 3, r.a, tVar);
                i |= 8;
            } else {
                if (iN != 4) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                wVar = (w) aVarB.A(eVar, 4, u.a, wVar);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new i0(i, l0Var, cVar2, lVar, tVar, wVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        i0 i0Var = (i0) obj;
        i0Var.getClass();
        w wVar = i0Var.e;
        t tVar = i0Var.d;
        l lVar = i0Var.c;
        c cVar = i0Var.b;
        l0 l0Var = i0Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || l0Var != null) {
            bVarB.k(eVar, 0, j0.a, l0Var);
        }
        if (bVarB.q(eVar) || cVar != null) {
            bVarB.k(eVar, 1, a.a, cVar);
        }
        if (bVarB.q(eVar) || lVar != null) {
            bVarB.k(eVar, 2, j.a, lVar);
        }
        if (bVarB.q(eVar) || tVar != null) {
            bVarB.k(eVar, 3, r.a, tVar);
        }
        if (bVarB.q(eVar) || wVar != null) {
            bVarB.k(eVar, 4, u.a, wVar);
        }
        bVarB.c(eVar);
    }
}
