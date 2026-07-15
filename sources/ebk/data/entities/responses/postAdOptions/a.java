package ebk.data.entities.responses.postAdOptions;

import androidx.transition.l0;
import ebk.data.entities.responses.postAdBuyNowOptions.i;
import ebk.data.entities.responses.postAdSuggestion.d;
import ebk.data.entities.responses.postAdSuggestion.f;
import ebk.data.entities.responses.postAdSuggestion.o;
import ebk.data.entities.responses.postAdSuggestion.q;
import kotlin.jvm.internal.n;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b0 {
    public static final a a;
    private static final e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.data.entities.responses.postAdOptions.PostAdOptionsResponse", aVar, 4);
        b1Var.k("buyNowOptionsResponse", true);
        b1Var.k("shippingOptionsResponse", true);
        b1Var.k("conditionsResponse", true);
        b1Var.k("categoryAlertResponse", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{ebk.data.entities.responses.postAdBuyNowOptions.a.a, io.ktor.utils.io.charsets.b.d(ebk.data.entities.responses.postAdShippingOptions.a.a), io.ktor.utils.io.charsets.b.d(o.a), io.ktor.utils.io.charsets.b.d(d.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        i iVar = null;
        ebk.data.entities.responses.postAdShippingOptions.c cVar2 = null;
        q qVar = null;
        f fVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                iVar = (i) aVarB.D(eVar, 0, ebk.data.entities.responses.postAdBuyNowOptions.a.a, iVar);
                i |= 1;
            } else if (iN == 1) {
                cVar2 = (ebk.data.entities.responses.postAdShippingOptions.c) aVarB.A(eVar, 1, ebk.data.entities.responses.postAdShippingOptions.a.a, cVar2);
                i |= 2;
            } else if (iN == 2) {
                qVar = (q) aVarB.A(eVar, 2, o.a, qVar);
                i |= 4;
            } else {
                if (iN != 3) {
                    l0.e(iN);
                    return null;
                }
                fVar = (f) aVarB.A(eVar, 3, d.a, fVar);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new c(i, iVar, cVar2, qVar, fVar);
    }

    @Override // kotlinx.serialization.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        f fVar = cVar.d;
        q qVar = cVar.c;
        ebk.data.entities.responses.postAdShippingOptions.c cVar2 = cVar.b;
        i iVar = cVar.a;
        e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !n.d(iVar, new i())) {
            bVarB.g(eVar, 0, ebk.data.entities.responses.postAdBuyNowOptions.a.a, iVar);
        }
        if (bVarB.q(eVar) || cVar2 != null) {
            bVarB.k(eVar, 1, ebk.data.entities.responses.postAdShippingOptions.a.a, cVar2);
        }
        if (bVarB.q(eVar) || qVar != null) {
            bVarB.k(eVar, 2, o.a, qVar);
        }
        if (bVarB.q(eVar) || fVar != null) {
            bVarB.k(eVar, 3, d.a, fVar);
        }
        bVarB.c(eVar);
    }
}
