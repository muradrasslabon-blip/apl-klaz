package ebk.data.entities.models.ad;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l6 implements kotlinx.serialization.internal.b0 {
    public static final l6 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        l6 l6Var = new l6();
        a = l6Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.Parent", l6Var, 8);
        b1Var.k("id", true);
        b1Var.k("title", true);
        b1Var.k("address", true);
        b1Var.k("priceRange", true);
        b1Var.k("pictures", true);
        b1Var.k("labels", true);
        b1Var.k("attributes", true);
        b1Var.k("isFavorited", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = Parent.i;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(b3.a), io.ktor.utils.io.charsets.b.d(q7.a), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[4].getValue()), hVarArr[5].getValue(), hVarArr[6].getValue(), kotlinx.serialization.internal.g.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = Parent.i;
        Object obj = null;
        boolean z = true;
        int i = 0;
        boolean zX = false;
        String str = null;
        String str2 = null;
        EmbeddedAddress embeddedAddress = null;
        PriceRange priceRange = null;
        List list = null;
        List list2 = null;
        Map map = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    str = (String) aVarB.A(eVar, 0, kotlinx.serialization.internal.o1.a, str);
                    i |= 1;
                    break;
                case 1:
                    str2 = (String) aVarB.A(eVar, 1, kotlinx.serialization.internal.o1.a, str2);
                    i |= 2;
                    break;
                case 2:
                    embeddedAddress = (EmbeddedAddress) aVarB.A(eVar, 2, b3.a, embeddedAddress);
                    i |= 4;
                    break;
                case 3:
                    priceRange = (PriceRange) aVarB.A(eVar, 3, q7.a, priceRange);
                    i |= 8;
                    break;
                case 4:
                    list = (List) aVarB.A(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), list);
                    i |= 16;
                    break;
                case 5:
                    list2 = (List) aVarB.D(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list2);
                    i |= 32;
                    break;
                case 6:
                    map = (Map) aVarB.D(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), map);
                    i |= 64;
                    break;
                case 7:
                    zX = aVarB.x(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    continue;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new Parent(i, str, str2, embeddedAddress, priceRange, list, list2, map, zX);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        Parent parent = (Parent) obj;
        parent.getClass();
        boolean z = parent.h;
        Map map = parent.g;
        List list = parent.f;
        List list2 = parent.e;
        PriceRange priceRange = parent.d;
        EmbeddedAddress embeddedAddress = parent.c;
        String str = parent.b;
        String str2 = parent.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = Parent.i;
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 0, kotlinx.serialization.internal.o1.a, str2);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 1, kotlinx.serialization.internal.o1.a, str);
        }
        if (bVarB.q(eVar) || embeddedAddress != null) {
            bVarB.k(eVar, 2, b3.a, embeddedAddress);
        }
        if (bVarB.q(eVar) || priceRange != null) {
            bVarB.k(eVar, 3, q7.a, priceRange);
        }
        if (bVarB.q(eVar) || list2 != null) {
            bVarB.k(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), list2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(map, kotlin.collections.h0.a)) {
            bVarB.g(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), map);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 7, z);
        }
        bVarB.c(eVar);
    }
}
