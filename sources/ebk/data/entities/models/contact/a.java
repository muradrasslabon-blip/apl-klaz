package ebk.data.entities.models.contact;

import androidx.transition.l0;
import java.util.List;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements kotlinx.serialization.internal.b0 {
    public static final a a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.data.entities.models.contact.ContactData", aVar, 3);
        b1Var.k("fields", true);
        b1Var.k("trackingAdType", true);
        b1Var.k("legalDisclaimers", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = c.d;
        return new kotlinx.serialization.b[]{hVarArr[0].getValue(), o1.a, hVarArr[2].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = c.d;
        boolean z = true;
        int i = 0;
        List list = null;
        String strM = null;
        List list2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                list = (List) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
                i |= 1;
            } else if (iN == 1) {
                strM = aVarB.m(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    l0.e(iN);
                    return null;
                }
                list2 = (List) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new c(i, list, strM, list2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        List list = cVar.c;
        String str = cVar.b;
        List list2 = cVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = c.d;
        boolean zQ = bVarB.q(eVar);
        kotlin.collections.g0 g0Var = kotlin.collections.g0.a;
        if (zQ || !kotlin.jvm.internal.n.d(list2, g0Var)) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 1, str);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, g0Var)) {
            bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
