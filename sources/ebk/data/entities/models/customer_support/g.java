package ebk.data.entities.models.customer_support;

import androidx.transition.l0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import com.google.android.gms.common.Scopes;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements b0 {
    public static final g a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        g gVar = new g();
        a = gVar;
        b1 b1Var = new b1("ebk.data.entities.models.customer_support.CustomerSupportCase", gVar, 7);
        b1Var.k(Scopes.EMAIL, false);
        b1Var.k("type", false);
        b1Var.k(AdjustSociomantic.SCMCategory, false);
        b1Var.k("subcategory", false);
        b1Var.k("reason", false);
        b1Var.k(AdjustSociomantic.SCMDescription, false);
        b1Var.k("attachment", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(d.a);
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, bVarD};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        f fVar = null;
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
                    strM3 = aVarB.m(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strM4 = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    strM5 = aVarB.m(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    strM6 = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    fVar = (f) aVarB.A(eVar, 6, d.a, fVar);
                    i |= 64;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new i(i, strM, strM2, strM3, strM4, strM5, strM6, fVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        String str = iVar.a;
        f fVar = iVar.g;
        bVarB.B(eVar, 0, str);
        bVarB.B(eVar, 1, iVar.b);
        bVarB.B(eVar, 2, iVar.c);
        bVarB.B(eVar, 3, iVar.d);
        bVarB.B(eVar, 4, iVar.e);
        bVarB.B(eVar, 5, iVar.f);
        if (bVarB.q(eVar) || fVar != null) {
            bVarB.k(eVar, 6, d.a, fVar);
        }
        bVarB.c(eVar);
    }
}
