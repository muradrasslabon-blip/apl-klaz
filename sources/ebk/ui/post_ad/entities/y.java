package ebk.ui.post_ad.entities;

import androidx.transition.l0;
import ebk.ui.post_ad.entities.SelectedShippingOption;
import java.util.List;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class y implements kotlinx.serialization.internal.b0 {
    public static final y a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        y yVar = new y();
        a = yVar;
        b1 b1Var = new b1("ebk.ui.post_ad.entities.SelectedShippingOption.Package", yVar, 1);
        b1Var.k("packageIds", false);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{SelectedShippingOption.Package.c[0].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = SelectedShippingOption.Package.c;
        boolean z = true;
        int i = 0;
        List list = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else {
                if (iN != 0) {
                    l0.e(iN);
                    return null;
                }
                list = (List) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
                i = 1;
            }
        }
        aVarB.c(eVar);
        return new SelectedShippingOption.Package(i, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        SelectedShippingOption.Package r4 = (SelectedShippingOption.Package) obj;
        r4.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.g(eVar, 0, (kotlinx.serialization.b) SelectedShippingOption.Package.c[0].getValue(), r4.b);
        bVarB.c(eVar);
    }
}
