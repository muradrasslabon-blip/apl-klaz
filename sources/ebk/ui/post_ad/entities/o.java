package ebk.ui.post_ad.entities;

import androidx.transition.l0;
import ebk.data.entities.models.AttributeMetadata;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class o implements kotlinx.serialization.internal.b0 {
    public static final o a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        o oVar = new o();
        a = oVar;
        b1 b1Var = new b1("ebk.ui.post_ad.entities.SelectedAttribute", oVar, 3);
        b1Var.k("attribute", false);
        b1Var.k("selectedValue", false);
        b1Var.k("selectedLocalizedValue", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{ebk.data.entities.models.l.a, o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        AttributeMetadata attributeMetadata = null;
        String strM = null;
        String strM2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                attributeMetadata = (AttributeMetadata) aVarB.D(eVar, 0, ebk.data.entities.models.l.a, attributeMetadata);
                i |= 1;
            } else if (iN == 1) {
                strM = aVarB.m(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    l0.e(iN);
                    return null;
                }
                strM2 = aVarB.m(eVar, 2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new SelectedAttribute(i, attributeMetadata, strM, strM2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        SelectedAttribute selectedAttribute = (SelectedAttribute) obj;
        selectedAttribute.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        ebk.data.entities.models.l lVar = ebk.data.entities.models.l.a;
        AttributeMetadata attributeMetadata = selectedAttribute.a;
        String str = selectedAttribute.c;
        bVarB.g(eVar, 0, lVar, attributeMetadata);
        bVarB.B(eVar, 1, selectedAttribute.b);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 2, str);
        }
        bVarB.c(eVar);
    }
}
