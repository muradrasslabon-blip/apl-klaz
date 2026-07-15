package ebk.data.entities.responses.postAdBuyNowOptions;

import androidx.transition.l0;
import kotlin.jvm.internal.n;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b0 {
    public static final a a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.data.entities.responses.postAdBuyNowOptions.PostAdBuyNowOptionsResponse", aVar, 5);
        b1Var.k("available", true);
        b1Var.k("kycIntroVisible", true);
        b1Var.k("oppTcText", true);
        b1Var.k("oppTcTextShort", true);
        b1Var.k("activateBuyNow", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        c cVar = c.a;
        return new kotlinx.serialization.b[]{gVar, gVar, cVar, cVar, gVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        boolean zX = false;
        boolean zX2 = false;
        boolean zX3 = false;
        h hVar = null;
        h hVar2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                zX = aVarB.x(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                zX2 = aVarB.x(eVar, 1);
                i |= 2;
            } else if (iN == 2) {
                hVar = (h) aVarB.D(eVar, 2, c.a, hVar);
                i |= 4;
            } else if (iN == 3) {
                hVar2 = (h) aVarB.D(eVar, 3, c.a, hVar2);
                i |= 8;
            } else {
                if (iN != 4) {
                    l0.e(iN);
                    return null;
                }
                zX3 = aVarB.x(eVar, 4);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new i(i, zX, zX2, hVar, hVar2, zX3);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        boolean z = iVar.e;
        h hVar = iVar.d;
        h hVar2 = iVar.c;
        boolean z2 = iVar.b;
        boolean z3 = iVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || z3) {
            bVarB.z(eVar, 0, z3);
        }
        if (bVarB.q(eVar) || z2) {
            bVarB.z(eVar, 1, z2);
        }
        if (bVarB.q(eVar) || !n.d(hVar2, new h())) {
            bVarB.g(eVar, 2, c.a, hVar2);
        }
        if (bVarB.q(eVar) || !n.d(hVar, new h())) {
            bVarB.g(eVar, 3, c.a, hVar);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 4, z);
        }
        bVarB.c(eVar);
    }
}
