package ebk.data.entities.models.bundle;

import com.adjust.sdk.plugin.AdjustSociomantic;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b0 implements kotlinx.serialization.internal.b0 {
    public static final b0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        b0 b0Var = new b0();
        a = b0Var;
        b1 b1Var = new b1("ebk.data.entities.models.bundle.BundleOption", b0Var, 5);
        b1Var.k("id", true);
        b1Var.k("durationDescription", true);
        b1Var.k("preselected", true);
        b1Var.k("renewable", true);
        b1Var.k(AdjustSociomantic.SCMSalePrice, true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(gVar);
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, gVar, bVarD, l0.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        boolean zX = false;
        String strM = null;
        String strM2 = null;
        Boolean bool = null;
        n0 n0Var = null;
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
                zX = aVarB.x(eVar, 2);
                i |= 4;
            } else if (iN == 3) {
                bool = (Boolean) aVarB.A(eVar, 3, kotlinx.serialization.internal.g.a, bool);
                i |= 8;
            } else {
                if (iN != 4) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                n0Var = (n0) aVarB.D(eVar, 4, l0.a, n0Var);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new d0(i, strM, strM2, zX, bool, n0Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        d0 d0Var = (d0) obj;
        d0Var.getClass();
        n0 n0Var = d0Var.e;
        Boolean bool = d0Var.d;
        boolean z = d0Var.c;
        String str = d0Var.b;
        String str2 = d0Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 0, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 1, str);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 2, z);
        }
        if (bVarB.q(eVar) || bool != null) {
            bVarB.k(eVar, 3, kotlinx.serialization.internal.g.a, bool);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(n0Var, new n0())) {
            bVarB.g(eVar, 4, l0.a, n0Var);
        }
        bVarB.c(eVar);
    }
}
