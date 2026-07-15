package ebk.data.entities.models.returns_warranty;

import androidx.transition.l0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements b0 {
    public static final b a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        b bVar = new b();
        a = bVar;
        b1 b1Var = new b1("ebk.data.entities.models.returns_warranty.ReturnPolicy", bVar, 4);
        b1Var.k("isEnabled", true);
        b1Var.k("periodInDays", true);
        b1Var.k("paidBy", true);
        b1Var.k(AdjustSociomantic.SCMDescription, true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.g.a), io.ktor.utils.io.charsets.b.d(j0.a), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) d.e[2].getValue()), io.ktor.utils.io.charsets.b.d(o1.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = d.e;
        boolean z = true;
        int i = 0;
        Boolean bool = null;
        Integer num = null;
        e eVar2 = null;
        String str = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                bool = (Boolean) aVarB.A(eVar, 0, kotlinx.serialization.internal.g.a, bool);
                i |= 1;
            } else if (iN == 1) {
                num = (Integer) aVarB.A(eVar, 1, j0.a, num);
                i |= 2;
            } else if (iN == 2) {
                eVar2 = (e) aVarB.A(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), eVar2);
                i |= 4;
            } else {
                if (iN != 3) {
                    l0.e(iN);
                    return null;
                }
                str = (String) aVarB.A(eVar, 3, o1.a, str);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new d(i, bool, num, eVar2, str);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        d dVar2 = (d) obj;
        dVar2.getClass();
        String str = dVar2.d;
        e eVar = dVar2.c;
        Integer num = dVar2.b;
        Boolean bool = dVar2.a;
        kotlinx.serialization.descriptors.e eVar2 = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar2);
        kotlin.h[] hVarArr = d.e;
        if (bVarB.q(eVar2) || bool != null) {
            bVarB.k(eVar2, 0, kotlinx.serialization.internal.g.a, bool);
        }
        if (bVarB.q(eVar2) || num != null) {
            bVarB.k(eVar2, 1, j0.a, num);
        }
        if (bVarB.q(eVar2) || eVar != null) {
            bVarB.k(eVar2, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), eVar);
        }
        if (bVarB.q(eVar2) || str != null) {
            bVarB.k(eVar2, 3, o1.a, str);
        }
        bVarB.c(eVar2);
    }
}
