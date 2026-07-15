package ebk.data.entities.models.ad;

import com.adjust.sdk.plugin.AdjustSociomantic;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a2 implements kotlinx.serialization.internal.b0 {
    public static final a2 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a2 a2Var = new a2();
        a = a2Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.Child", a2Var, 6);
        b1Var.k("id", false);
        b1Var.k("title", true);
        b1Var.k("address", true);
        b1Var.k(AdjustSociomantic.SCMSalePrice, false);
        b1Var.k("attributes", true);
        b1Var.k("pictures", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = Child.g;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, io.ktor.utils.io.charsets.b.d(b3.a), l7.a, hVarArr[4].getValue(), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[5].getValue())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = Child.g;
        boolean z = true;
        int i = 0;
        String strM = null;
        String strM2 = null;
        EmbeddedAddress embeddedAddress = null;
        Price price = null;
        Map map = null;
        List list = null;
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
                    embeddedAddress = (EmbeddedAddress) aVarB.A(eVar, 2, b3.a, embeddedAddress);
                    i |= 4;
                    break;
                case 3:
                    price = (Price) aVarB.D(eVar, 3, l7.a, price);
                    i |= 8;
                    break;
                case 4:
                    map = (Map) aVarB.D(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), map);
                    i |= 16;
                    break;
                case 5:
                    list = (List) aVarB.A(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list);
                    i |= 32;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new Child(i, strM, strM2, embeddedAddress, price, map, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        Child child = (Child) obj;
        child.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = Child.g;
        String str = child.a;
        List list = child.f;
        Map map = child.e;
        EmbeddedAddress embeddedAddress = child.c;
        String str2 = child.b;
        bVarB.B(eVar, 0, str);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 1, str2);
        }
        if (bVarB.q(eVar) || embeddedAddress != null) {
            bVarB.k(eVar, 2, b3.a, embeddedAddress);
        }
        bVarB.g(eVar, 3, l7.a, child.d);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(map, kotlin.collections.h0.a)) {
            bVarB.g(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), map);
        }
        if (bVarB.q(eVar) || list != null) {
            bVarB.k(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
