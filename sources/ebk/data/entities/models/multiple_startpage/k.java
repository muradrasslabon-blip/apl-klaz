package ebk.data.entities.models.multiple_startpage;

import androidx.transition.l0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements b0 {
    public static final k a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        k kVar = new k();
        a = kVar;
        b1 b1Var = new b1("ebk.data.entities.models.multiple_startpage.SubEntry", kVar, 4);
        b1Var.k("id", false);
        b1Var.k("title", false);
        b1Var.k("link", false);
        b1Var.k("hasChildren", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.g.a);
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, bVarD};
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
        Boolean bool = null;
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
            } else if (iN == 2) {
                strM3 = aVarB.m(eVar, 2);
                i |= 4;
            } else {
                if (iN != 3) {
                    l0.e(iN);
                    return null;
                }
                bool = (Boolean) aVarB.A(eVar, 3, kotlinx.serialization.internal.g.a, bool);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new m(i, strM, strM2, strM3, bool);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        m mVar = (m) obj;
        mVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.B(eVar, 0, mVar.a);
        bVarB.B(eVar, 1, mVar.b);
        bVarB.B(eVar, 2, mVar.c);
        bVarB.k(eVar, 3, kotlinx.serialization.internal.g.a, mVar.d);
        bVarB.c(eVar);
    }
}
