package ebk.ui.post_ad.state.view;

import androidx.transition.l0;
import java.util.List;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements kotlinx.serialization.internal.b0 {
    public static final d a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        d dVar = new d();
        a = dVar;
        b1 b1Var = new b1("ebk.ui.post_ad.state.view.BundleDetailsViewState", dVar, 2);
        b1Var.k("title", false);
        b1Var.k("bullets", false);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{o1.a, f.c[1].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = f.c;
        boolean z = true;
        int i = 0;
        String strM = null;
        List list = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else {
                if (iN != 1) {
                    l0.e(iN);
                    return null;
                }
                list = (List) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new f(strM, i, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = f.c;
        bVarB.B(eVar, 0, fVar.a);
        bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), fVar.b);
        bVarB.c(eVar);
    }
}
