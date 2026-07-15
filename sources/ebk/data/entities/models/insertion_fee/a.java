package ebk.data.entities.models.insertion_fee;

import androidx.transition.l0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import kotlin.jvm.internal.n;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b0 {
    public static final a a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.data.entities.models.insertion_fee.InsertionFee", aVar, 3);
        b1Var.k("articlePriceId", true);
        b1Var.k(AdjustSociomantic.SCMSalePrice, true);
        b1Var.k("reason", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(d.a);
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, bVarD};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String strM = null;
        String strM2 = null;
        f fVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                strM2 = aVarB.m(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    l0.e(iN);
                    return null;
                }
                fVar = (f) aVarB.A(eVar, 2, d.a, fVar);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new c(i, strM, strM2, fVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        f fVar = cVar.c;
        String str = cVar.b;
        String str2 = cVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !n.d(str2, "")) {
            bVarB.B(eVar, 0, str2);
        }
        if (bVarB.q(eVar) || !n.d(str, "")) {
            bVarB.B(eVar, 1, str);
        }
        if (bVarB.q(eVar) || fVar != null) {
            bVarB.k(eVar, 2, d.a, fVar);
        }
        bVarB.c(eVar);
    }
}
